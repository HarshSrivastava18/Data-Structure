class Solution {
    public boolean canAliceWin(int n) {
        return !((0 <= n && n < 10) || (18 < n && n < 27) ||
                 (33 < n && n < 40) || (44 < n && n < 49));
    }
}