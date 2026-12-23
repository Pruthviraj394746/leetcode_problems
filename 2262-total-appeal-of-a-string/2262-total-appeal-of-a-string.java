class Solution {
    public long appealSum(String s) {
        long ans = 0;
        long sum = 0;

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            sum += i - last[c];
            ans += sum;

            last[c] = i;
        }

        return ans;
    }
}