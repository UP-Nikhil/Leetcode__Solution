//https://leetcode.com/problems/shortest-common-supersequence/description/
public class SCS {

    public String shortestCommonSupersequence(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int dp[][] = new int[m + 1][n + 1];

        // tabulation;
        for (int i = 1; i < m + 1; i++) {
            for (int j = 1; j < n + 1; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }

        // Build String;
        StringBuilder ans = new StringBuilder();
        int i = m;
        int j = n;

        while (i > 0 && j > 0) {

            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                ans.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                ans.append(s1.charAt(i - 1));
                i--;
            } else {
                ans.append(s2.charAt(j - 1));
                j--;
            }
        }

        while (i > 0) {
            ans.append(s1.charAt(i - 1));
            i--;
        }

        while (j > 0) {
            ans.append(s2.charAt(j - 1));
            j--;
        }

        return ans.reverse().toString();
    }
    public static void main(String[] args) {
        
    }
}
