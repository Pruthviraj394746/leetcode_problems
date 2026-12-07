
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {

                // Already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Place bucket on the right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise, place bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // No available position
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
