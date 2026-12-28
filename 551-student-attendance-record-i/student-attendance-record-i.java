class Solution {
    public boolean checkRecord(String s) {
        int absent = 0;
        int late = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'A') {
                absent++;
            }
            if (c == 'L') {
                late++;
            } else {
                late = 0;
            }
            if (absent >= 2 || late >= 3) {
                return false;
            }
        }
        return true;
    }
}