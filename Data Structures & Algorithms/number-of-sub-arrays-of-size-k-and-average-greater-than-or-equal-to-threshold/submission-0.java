class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int start = 0;
        int end = k;
        int n = arr.length;
        int output = 0;
        while (end <= n) {
            int currSubArrSum = 0;
            for (int i = start; i < end; i++) {
                currSubArrSum += arr[i];
            }
            int currAvg = (currSubArrSum / k);
            System.out.println(currSubArrSum);
            if (currAvg >= threshold) {
                output++;
            }
            start++;
            end++;
        }
        return output;
    }
}