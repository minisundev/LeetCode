class Solution {
    public int calPoints(String[] operations) {
        int sum = 0;

        List<Integer> list = new ArrayList<>();

        for(String s : operations){
            if(s.equals("+")){
                int i = list.get(list.size()-1) + list.get(list.size()-2);
                list.add(i);
                sum += i;
            }else if(s.equals("D")){
                int i = list.get(list.size()-1)*2;
                list.add(i);
                sum += i;
            }else if(s.equals("C")){
                int i = list.remove(list.size()-1);
                sum -= i;
            }else{
                int i = Integer.parseInt(s);
                sum += i;
                list.add(i);
            }
            //System.out.println(s+" :"+sum);
        }

        return sum;
    }
}