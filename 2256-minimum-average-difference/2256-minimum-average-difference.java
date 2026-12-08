
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        long prefix = 0;

        for (int num : nums) {
            total += num;
        }

        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            long left = prefix / (i + 1);
            long right = 0;

            if (i < n - 1) {
                right = (total - prefix) / (n - i - 1);
            }

            long diff = Math.abs(left - right);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
