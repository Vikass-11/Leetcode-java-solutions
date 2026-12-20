class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res=0,count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                count=0;
            }else{
                count++;
            }
            if(res<count){
                res=count;
            }
        }
        return res;
    }
}