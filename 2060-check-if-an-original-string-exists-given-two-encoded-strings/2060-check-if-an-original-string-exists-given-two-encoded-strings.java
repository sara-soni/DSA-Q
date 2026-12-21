class Solution {
    String a, b;
    int n, m;
    Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1; b = s2;
        n = a.length(); m = b.length();
        memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (memo[i][j][diff + 1000] != null) return memo[i][j][diff + 1000];

        boolean res = false;
        if (diff == 0 && i < n && j < m
                && Character.isLetter(a.charAt(i)) && Character.isLetter(b.charAt(j))) {
            res = a.charAt(i) == b.charAt(j) && dfs(i + 1, j + 1, 0);
        } else {
            if (i < n && Character.isDigit(a.charAt(i)) && diff <= 0) {
                int num = 0;
                for (int k = i; k < n && k < i + 3 && Character.isDigit(a.charAt(k)); k++) {
                    num = num * 10 + (a.charAt(k) - '0');
                    if (dfs(k + 1, j, diff + num)) { res = true; break; }
                }
            }
            if (!res && j < m && Character.isDigit(b.charAt(j)) && diff >= 0) {
                int num = 0;
                for (int k = j; k < m && k < j + 3 && Character.isDigit(b.charAt(k)); k++) {
                    num = num * 10 + (b.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - num)) { res = true; break; }
                }
            }
            if (!res && diff > 0 && j < m && Character.isLetter(b.charAt(j)))
                res = dfs(i, j + 1, diff - 1);
            if (!res && diff < 0 && i < n && Character.isLetter(a.charAt(i)))
                res = dfs(i + 1, j, diff + 1);
        }
        return memo[i][j][diff + 1000] = res;
    }
}