//https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1
public class MCM {

    public  int matrixMultiplication(int arr[]) {

        int n = arr.length;

        Integer dp[][] = new Integer[n][n];

        return helper(arr, 1, n - 1, dp);
    }

    static int helper(int arr[], int i, int j, Integer dp[][]) {

        if (i == j) {
            return 0;
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        int minCost = Integer.MAX_VALUE;

        for (int k = i; k < j; k++) {

            int cost = helper(arr, i, k, dp)
                    + helper(arr, k + 1, j, dp)
                    + arr[i - 1] * arr[k] * arr[j];

            minCost = Math.min(minCost, cost);
        }

        return dp[i][j] = minCost;
    }

    public static void main(String[] args) {

    }
}
