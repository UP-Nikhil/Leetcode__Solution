//https://www.geeksforgeeks.org/problems/subset-sum-problem-1611555638/1

class Solution {

    // // Recursive relation;

    // static boolean isSubsetSum(int arr[], int sum) {
    // int n = arr.length;
    // return helper(arr, sum, n);
    // }

    // private static boolean helper(int arr[], int target, int n) {
    // if (target == 0) {
    // return true;
    // }
    // if (n == 0) {
    // return false;
    // }
    // if (arr[n - 1] <= target) {

    // boolean include = helper(arr, target - arr[n - 1], n - 1);

    // boolean exclude = helper(arr, target, n - 1);

    // return include || exclude;
    // }
    // else {
    // return helper(arr, target, n - 1);
    // }

    // }

    // // Using memoization;

    // static boolean isSubsetSum(int arr[], int sum) {
    // int n = arr.length;
    // Boolean dp[][] = new Boolean[n + 1][sum + 1];

    // return helper(arr, sum, n, dp);
    // }

    // private static boolean helper(int arr[], int target, int n, Boolean dp[][])
    // {

    // if (target == 0) {
    // return true;
    // }

    // if (n == 0) {
    // return false;
    // }

    // // Already calculated?
    // if (dp[n][target] != null) {
    // return dp[n][target];
    // }

    // if (arr[n - 1] <= target) {

    // boolean include = helper(arr, target - arr[n - 1], n - 1, dp);

    // boolean exclude = helper(arr, target, n - 1, dp);

    // dp[n][target] = include || exclude;
    // } else {
    // dp[n][target] = helper(arr, target, n - 1, dp);
    // }

    // return dp[n][target];
    // }

    // */

    static boolean isSubsetSum(int arr[], int sum) {
        int n = arr.length;
        Boolean dp[][] = new Boolean[n + 1][sum + 1];

        // intialization;
        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < sum + 1; j++) {
                if (i == 0) {
                    dp[i][j] = false;
                }
                if (j == 0) {
                    dp[i][j] = true;
                }
            }
        }

        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < sum + 1; j++) {
                if (arr[i - 1] <= j) {

                    boolean include = dp[i - 1][j - arr[i - 1]];
                    boolean exclude = dp[i - 1][j];

                    dp[i][j] = include || exclude;
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][sum];
    }

    public static void main(String[] args) {

    }
}