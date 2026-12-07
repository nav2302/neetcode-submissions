class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numberIndexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (numberIndexMap.containsKey(complement)) {
                return new int[]{numberIndexMap.get(complement), i};
            }

            numberIndexMap.put(nums[i], i);
        }

        return new int[]{};
    }
}
