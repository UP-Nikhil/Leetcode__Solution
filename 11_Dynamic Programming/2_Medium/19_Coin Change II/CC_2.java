//https://leetcode.com/problems/coin-change-ii/description/

public class CC_2 {

/*
    public int change(int amount, int[] coins) {

        int n = coins.length;
        int dp[][] = new int[n + 1][amount + 1];

        // Initialization
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return helper(coins, amount, n, dp);
    }

    private int helper(int coins[], int amount, int n, int dp[][]) {

        // Base case
        if (amount == 0) {
            return 1;
        }

        if (n == 0) {
            return 0;
        }

        // Memoization
        if (dp[n][amount] != -1) {
            return dp[n][amount];
        }

        if (coins[n - 1] <= amount) {

            // Include
            int include = helper(
                    coins, amount - coins[n - 1], n, dp);

            // Exclude
            int exclude = helper(
                    coins, amount, n - 1, dp);

            dp[n][amount] = include + exclude;

        } else {

            dp[n][amount] = helper(
                    coins, amount, n - 1, dp);
        }

        return dp[n][amount];
    }

    */
    public int change(int amount, int[] coins) {
    
        int n = coins.length;
        int dp[][] = new int[n + 1][amount + 1];
    
        // Initialization
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }
    
        // Tabulation
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= amount; j++) {
    
                if (coins[i - 1] <= j) {
    
                    int include = dp[i][j - coins[i - 1]];
                    int exclude = dp[i - 1][j];
    
                    dp[i][j] = include + exclude;
    
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
    
        return dp[n][amount];
    }
    public static void main(String[] args) {
        
    }
}
