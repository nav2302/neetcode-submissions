class Solution {
    // [1,7,3,6,5,6] = 28
    //[0,1,8,11,17,22,28]
    //[0==27, 1==20, 8==28-3-8,11==28-6-11, ....]
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }
}