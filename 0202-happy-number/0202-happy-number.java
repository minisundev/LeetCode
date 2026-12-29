class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while(n!=1){
            int i = n;
            int sum = 0;

            while(i>0){
                int mod = i%10;
                i = i/10;
                sum += mod*mod;
                //System.out.println("i: "+i+" mod: "+ mod);
            }

            //System.out.println("sum: "+ sum);

            if(set.contains(sum)){
                return false;
            }

            set.add(sum);
            n = sum;
            
        }
        return true;
    }
}