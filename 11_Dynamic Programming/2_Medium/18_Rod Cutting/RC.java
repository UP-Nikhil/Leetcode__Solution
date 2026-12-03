//Rod Cutting


public class RC {

  // using  recursion;
  /*
public int cutRod(int[] price) {
  int n = price.length;
  int W = price.length;
  int length[] = new int[n];
  for (int i = 0; i < n; i++) {
    length[i] = i + 1;
  }

  return Unbounded_knapsack(price, length, W, n);
}

private int Unbounded_knapsack(int price[], int length[], int W, int n) {
  if (n == 0 || W == 0) {
    return 0;
  }
  if (length[n - 1] <= W) {
    int take = price[n - 1] +
               Unbounded_knapsack(price, length, W - length[n - 1], n);
    int skip =  Unbounded_knapsack(price, length, W, n -1);

    return Math.max(take, skip);
  } else {
    return Unbounded_knapsack(price, length, W, n - 1);
  }
}



//---------------------------------------------------------------------//
*/

  // Using Memoization;

  /*
  public int cutRod(int[] price) {
    int n = price.length;
    int W = price.length;
    int length[] = new int[n];

    for (int i = 0; i < n; i++) {
      length[i] = i + 1;
    }

    Integer dp[][] = new Integer[n + 1][W + 1];

    return Unbounded_knapsack(price, length, W, n, dp);
  }



  private int Unbounded_knapsack(int price[], int length[], int W, int n,
                                 Integer dp[][]) {
    if (n == 0 || W == 0) {
      return 0;
    }

    // why we are not use dp[n-1][W-1]  int this line, Because our questin is 1
  index
    // base;
    if (dp[n][W] != null) {
      return dp[n][W];
    }
    if (length[n - 1] <= W) {
      int take = price[n - 1] +
                 Unbounded_knapsack(price, length, W - length[n - 1], n, dp);
      int skip = Unbounded_knapsack(price, length, W, n - 1, dp);

      dp[n][W] = Math.max(take, skip);
    } else {
      dp[n][W] = Unbounded_knapsack(price, length, W, n - 1, dp);
    }

    return dp[n][W];
  }
  */

  
 //---------------------------------------------------------------------//

  // Using Tabulation;
  public int cutRod(int[] price) {
    int n = price.length;
    int W = n;
    int[][] dp = new int[n + 1][W + 1];

    // Initialization (optional in Java since int arrays default to 0)
    // for (int i = 0; i < n + 1; i++) {
    //   for (int j = 0; j < W + 1; j++) {
    //     if (i == 0 || j == 0) {
    //       dp[i][j] = 0;
    //     }
    //   }
    // }

    // Unbounded Knapsack DP
    for (int i = 1; i < n + 1; i++) {
      for (int j = 1; j < W + 1; j++) {
        if (i <= j) {
          int take = price[i - 1] + dp[i][j - i];
          int skip = dp[i - 1][j];
          dp[i][j] = Math.max(take, skip);
        } else {
          dp[i][j] = dp[i - 1][j];
        }
      }
    }

    return dp[n][W];
  }
  
  public static void main(String[] args) {
    
  }
}

// space optimazation

/*
public int cutRod(int[] price) {
        int n = price.length;
             int[] dp = new int[n + 1];


        for (int i = 1; i <= n; i++) {
         ं for (int j = i; j <= n; j++) {
                dp[j] = Math.max(dp[j], price[i - 1] + dp[j - i]);
            }
        }

        return dp[n];
    }
}

*/