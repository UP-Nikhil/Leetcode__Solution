//https://leetcode.com/problems/target-sum/description/

public class TS {
   

    /*
    private int way( int i , int nums[] , int target){
        if(i == nums.length) {
            if(target == 0) return 1;
            else return 0;
        }
        int sub = way(i+1, nums, target - nums[i]);
        int add = way(i+1, nums, target + nums[i]);
        return add+sub;
    }
    public int findTargetSumWays(int[] nums, int target) {
        return way(0, nums, target);
        
    }
    */

    public int findTargetSumWays(int[] nums, int target) {

        int n = nums.length;
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (Math.abs(target) > sum ||
                (sum + target) % 2 != 0) {
            return 0;
        }

        int newTarget = (sum + target) / 2;

        Integer[][] dp = new Integer[n + 1][newTarget + 1];

        return helper(nums, newTarget, n, dp);
    }

    private int helper(int[] arr, int target,
            int n, Integer[][] dp) {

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

        return dp[n][target] = include + exclude;
    }

    public static void main(String[] args) {
        
    }

}

