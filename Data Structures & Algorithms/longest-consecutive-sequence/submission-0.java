class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Set<Integer> set = new TreeSet<>();
        for (int num : nums) {
            set.add(num);
        }
        List<Integer> list = new ArrayList<>(set);
        int result = 1;
        int finalRes = 1;
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) - 1 == list.get(i - 1)) {
                result++;
            } else {
                result = 1;
            }
            finalRes = Math.max(result, finalRes);
        }

        return finalRes;
    }
}
