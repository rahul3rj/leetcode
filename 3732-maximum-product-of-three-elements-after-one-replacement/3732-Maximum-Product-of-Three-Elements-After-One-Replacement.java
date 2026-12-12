class Solution {
    public long maxProduct(int[] nums) {
        if (nums.length < 2) return 0;
        long max1 = 0;
        long max2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (Math.abs(nums[i]) > max1) {
                max2 = max1;
                max1 = Math.abs(nums[i]);
            }else if (Math.abs(nums[i]) > max2){
                max2 = Math.abs(nums[i]);
            }
        }
        return max1 * max2 * 100000;
    }
}