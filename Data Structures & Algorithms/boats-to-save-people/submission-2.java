class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int count=0;
        int left=0;
        int right=people.length-1;

        java.util.Arrays.sort(people);
        while(left<=right){
            if(people[left]+people[right]<=limit){
                left++;
                right--;
                count++;
            }else{
                right--;
                count++;
            }
        }
        return count;
    }
}