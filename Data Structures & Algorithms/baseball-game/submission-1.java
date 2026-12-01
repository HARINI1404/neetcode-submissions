class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s=new Stack<>();
        int sum=0;

        for(String op:operations){
            if(op.equals("+")){
                int last=s.pop();
                int second=s.peek();
                int newc=last+second;
                s.push(last);
                s.push(newc);
            }
            else if(op.equals("D")){
                s.push(2*s.peek());
            }
            else if(op.equals("C")){
                s.pop();
            }else{
                s.push(Integer.parseInt(op));
            }
        }
        for(int score:s){
            sum+=score;
        }
        return sum;
    }
}