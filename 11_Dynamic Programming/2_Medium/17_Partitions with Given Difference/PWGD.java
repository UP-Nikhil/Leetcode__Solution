//https://www.geeksforgeeks.org/problems/partitions-with-given-difference/1

public class PWGD {

    static final int MOD = 1000000007;

    public int countPartitions(int[] arr, int diff) {

        int sum = 0;
        int n = arr.length;

        for (int a : arr) {
            sum += a;
        }

        if (diff > sum || (sum + diff) % 2 != 0) {
            return 0;
        }

        int target = (sum + diff) / 2;

        Integer[][] dp = new Integer[n + 1][target + 1];

        return helper(arr, target, n, dp);
    }

    private int helper(int[] arr, int target, int n,
            Integer[][] dp) {

        if (n == 0) {
            return target == 0 ? 1 : 0;
        }

        if (dp[n][target] != null) {
            return dp[n][target];
        }

        int exclude = helper(arr, target, n - 1, dp);

        int include = 0;

        if (arr[n - 1] <= target) {
            include = helper(arr, target - arr[n - 1], n - 1, dp);
        }

        return dp[n][target] = (include + exclude) % MOD;
    }

    public static void main(String[] args) {

    }

}