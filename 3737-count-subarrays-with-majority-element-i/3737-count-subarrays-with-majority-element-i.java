class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        int answer = 0;

        int [][] count = new int [n+1][2];

        for(int i=1; i<=n; i++){
            int now = nums[i-1];

            if(now==target){
                count[i][0] = count[i-1][0] +1;
                count[i][1] = count[i-1][1];
            }else{
                count[i][0] = count[i-1][0];
                count[i][1] = count[i-1][1]+1;
            }

            for(int j=0; j<i; j++){
                int yes = count[i][0] - count[j][0];
                int no =  count[i][1] - count[j][1];
                if(no==0 || yes>no){
                    //System.out.println(j+" - "+i);
                    answer++;
                }
            }
        }


        return answer;
    }
}