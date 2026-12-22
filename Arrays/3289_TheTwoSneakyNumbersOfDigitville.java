class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int k=0;
        int[] result = new int[2];
        int[] count=new int[nums.length];
        for(int num:nums){
            count[num]++;
            if(count[num]==2){
                result[k++]=num;
            }
        }
        return result;
    }
}