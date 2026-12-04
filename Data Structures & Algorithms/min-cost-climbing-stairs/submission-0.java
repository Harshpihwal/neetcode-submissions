class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[] dp=new int[n+1];
        for(int i=0;i<=n;i++){
            dp[i]=-1;
        }
        return Math.min(f(n-1,dp,cost), f(n-2,dp,cost));
    }

    private int f(int idx,int[] dp,int[] cost){
        if(idx==0){
            return cost[idx];
        }
        if(idx<0){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int left=f(idx-1,dp,cost)+cost[idx];
        int right=f(idx-2,dp,cost)+cost[idx];
        return dp[idx]=Math.min(left,right);
    }
}
