//https://leetcode.com/problems/coin-change/description/
 import java.util.*;
public class CC {
    // Unbounded knapstakc;

    // usign memoization;
    /*
    static int coinChange(int coins[], int sum) {
    
        int n = coins.length;
        int dp[][] = new int[n + 1][sum + 1];
    
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], -1);
        }
    
        int ans = helper(coins, sum, n, dp);
    
        if (ans == Integer.MAX_VALUE - 1) {
            return -1;
        }
    
        return ans;
    }
    
    static int helper(int coins[], int sum, int n, int dp[][]) {
    
        if (sum == 0) {
            return 0;
        }
    
        if (n == 0) {
            return Integer.MAX_VALUE - 1;
        }
    
        if (dp[n][sum] != -1) {
            return dp[n][sum];
        }
    
        if (coins[n - 1] <= sum) {
    
            int include = 1 + helper(coins, sum - coins[n - 1], n, dp);
    
            int exclude = helper(coins, sum, n - 1, dp);
    
            dp[n][sum] = Math.min(include, exclude);
    
        } else {
            dp[n][sum] = helper(coins, sum, n - 1, dp);
        }
    
        return dp[n][sum];
    }
    
    */

   // Tabulation
    public int coinChange(int[] coins, int amount) {

        int n = coins.length;
        int dp[][] = new int[n + 1][amount + 1];

        for (int j = 1; j <= amount; j++) {
            dp[0][j] = Integer.MAX_VALUE - 1;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= amount; j++) {

                if (coins[i - 1] <= j) {

                    int include = 1 + dp[i][j - coins[i - 1]];
                    int exclude = dp[i - 1][j];

                    dp[i][j] = Math.min(include, exclude);

                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        if (dp[n][amount] == Integer.MAX_VALUE - 1) {
            return -1;
        }

        return dp[n][amount];
    }
    public static void main(String[] args) {
        
    }
}
