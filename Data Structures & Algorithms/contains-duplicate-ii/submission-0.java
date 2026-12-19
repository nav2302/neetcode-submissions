class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> numMapWithIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (numMapWithIndex.containsKey(nums[i])) {
                if (i - numMapWithIndex.get(nums[i]) <= k) {
                    return true;
                }
            }
            numMapWithIndex.put(nums[i], i);
        }
        return false;
    }
}