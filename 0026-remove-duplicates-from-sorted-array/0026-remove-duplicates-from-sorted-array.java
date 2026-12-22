class Solution {
    public int removeDuplicates(int[] nums) {
        int interpos=0;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]!=nums[i+1]){
                nums[interpos]=nums[i];
                interpos++;
            }
        }
        nums[interpos]=nums[nums.length-1];
        interpos++;
        return interpos;
    }
}