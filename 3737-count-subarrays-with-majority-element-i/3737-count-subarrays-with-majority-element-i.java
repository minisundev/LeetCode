class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        int answer = 0;

        int [] count = new int [n+1];//yes target
        Map<Integer,Integer> lteMe = new HashMap<>(); //나 포함
        Map<Integer,Integer> me = new HashMap<>(); //나만

        me.put(0,1);
        lteMe.put(0,1);

        for(int i=1; i<=n; i++){
            int now = nums[i-1];

            if(now==target){
                count[i] = count[i-1] +1;
            }else{
                count[i] = count[i-1];
            }

            int prefix =  2*count[i]-i;
            int prevPrefix = 2*count[i-1]-(i-1);
            //나만 업데이트하기
            int newMe = me.getOrDefault(prefix,0)+1;
            me.put(prefix, newMe);

            //나 포함 업데이트하기
            if(prevPrefix < prefix){ //첫번째거나 올라왔을때
                int lte = lteMe.getOrDefault(prefix-1,0);//나 포함 전단계에
                //나만을 더함
                int newLteMe = lte + newMe;
                lteMe.put(prefix,newLteMe);
                answer += newLteMe - newMe;
            }else{ //내려왔을때
                //그냥 나 포함 있던거에 +1
                int lte = lteMe.getOrDefault(prefix,0);
                int newLteMe = lte + 1;
                lteMe.put(prefix,newLteMe);
                answer += newLteMe - newMe;
            }
        }

        return answer;
    }
}