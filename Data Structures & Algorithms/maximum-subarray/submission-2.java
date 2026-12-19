class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int res = nums[0];
        int curr = 0;
        for(int i=0;i<n;i++){
            curr += nums[i];
            res = Math.max(res, curr);
            if(curr < 0){
                curr = 0;
            }
        }
        return res;
    }
}
