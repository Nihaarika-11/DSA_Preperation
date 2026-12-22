class Solution {
    public int removeElement(int[] nums, int val) {
        int interpos=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[interpos]=nums[i];
                interpos++;




            }

        }
        return interpos;
    }
}