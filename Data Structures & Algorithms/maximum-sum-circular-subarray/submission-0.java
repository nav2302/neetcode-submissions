class Solution {
    // Subtract minimum kadane from maximum kadane you get the answer
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum = nums[0];
        int minSum = nums[0];
        int currMax = 0;
        int currMin = 0;
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
            currMax += num;
            maxSum = Math.max(maxSum, currMax);
            if (currMax < 0) {
                currMax = 0;
            }
            currMin += num;
            minSum = Math.min(minSum, currMin);
            if (currMin > 0) {
                currMin = 0;
            }
        }
        if (maxSum < 0) {
            return maxSum;
        }
        return Math.max(maxSum, totalSum - minSum);
    }
}