import java.util.*;

class Solution {

    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        visited.clear();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        // Read numbers from s1
        int num = 0;

        for (int p = i; p < s1.length()
                && p < i + 3
                && Character.isDigit(s1.charAt(p)); p++) {

            num = num * 10 + (s1.charAt(p) - '0');

            if (dfs(s1, s2, p + 1, j, diff + num)) {
                return true;
            }
        }

        // Read numbers from s2
        num = 0;

        for (int p = j; p < s2.length()
                && p < j + 3
                && Character.isDigit(s2.charAt(p)); p++) {

            num = num * 10 + (s2.charAt(p) - '0');

            if (dfs(s1, s2, i, p + 1, diff - num)) {
                return true;
            }
        }

        // s1 has extra unmatched characters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // s2 has extra unmatched characters
        else if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both characters must match
        else if (diff == 0
                && i < s1.length()
                && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        visited.add(key);
        return false;
    }
}