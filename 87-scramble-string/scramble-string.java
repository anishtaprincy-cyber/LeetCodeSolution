class Solution {
    public boolean isScramble(String s1, String s2) {
        int n = s1.length();

        if (n != s2.length()) {
            return false;
        }

        Boolean[][][] memo = new Boolean[n][n][n + 1];

        return solve(s1, s2, 0, 0, n, memo);
    }

    private boolean solve(String s1, String s2,
                          int i, int j, int len,
                          Boolean[][][] memo) {

        if (memo[i][j][len] != null) {
            return memo[i][j][len];
        }

        if (s1.regionMatches(i, s2, j, len)) {
            return memo[i][j][len] = true;
        }

        int[] freq = new int[26];

        for (int k = 0; k < len; k++) {
            freq[s1.charAt(i + k) - 'a']++;
            freq[s2.charAt(j + k) - 'a']--;
        }

        for (int x : freq) {
            if (x != 0) {
                return memo[i][j][len] = false;
            }
        }

        for (int k = 1; k < len; k++) {

            // Without swapping
            if (solve(s1, s2, i, j, k, memo) &&
                solve(s1, s2, i + k, j + k,
                      len - k, memo)) {

                return memo[i][j][len] = true;
            }

            // With swapping
            if (solve(s1, s2, i, j + len - k,
                      k, memo) &&
                solve(s1, s2, i + k, j,
                      len - k, memo)) {

                return memo[i][j][len] = true;
            }
        }

        return memo[i][j][len] = false;
    }
}