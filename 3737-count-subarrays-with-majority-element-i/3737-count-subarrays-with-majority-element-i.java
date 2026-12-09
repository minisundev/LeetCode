class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        int answer = 0;

        int [] count = new int [n+1];//yes target

        for(int i=1; i<=n; i++){
            int now = nums[i-1];

            if(now==target){
                count[i] = count[i-1] +1;
            }else{
                count[i] = count[i-1];
            }

            for(int j=0; j<i; j++){
                int yes = count[i] - count[j];
                int no =  (i-count[i]) - (j-count[j]);
                if(no==0 || yes>no){
                    //System.out.println(j+" - "+i);
                    answer++;
                }
            }
        }


        return answer;
    }
}