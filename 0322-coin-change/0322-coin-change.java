class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n+1][amount+1];
        int max = Integer.MAX_VALUE-1;
        for(int i=0; i<=n; i++){
            for(int j=0; j<dp[0].length; j++){
                if(i==0){
                    dp[i][j] = max;
                }
                if(i==1){
                    if(j%coins[0]==0){
                        dp[i][j] = j/coins[0];
                    } else {
                        dp[i][j] = max;
                    }
                }
                if(j==0){
                    dp[i][j] = 0;
                }
            }
        }
        dp[0][0] = max;
        for(int i=1; i<=n; i++){
            for(int j=1; j<dp[i].length; j++){
                if(coins[i-1]<=j){
                    dp[i][j] = Math.min(1+dp[i][j-coins[i-1]],dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];;
                }
            }
        }
        if(dp[n][amount]==2147483646){
            return -1;
            
        }
        return dp[n][amount];
    }
}