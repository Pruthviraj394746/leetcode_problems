import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> list = new ArrayList<>();

        for (int count : freq) {
            if (count > 0) {
                list.add(count);
            }
        }

        Collections.sort(list);

        int ans = 0;
        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            ans += list.get(i);
        }

        return ans;
    }
}