class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        dp[0]=1;
        for(int i=1;i<=n;i++){
            int left=0;
            int right=0;
            if(i-1>=0){
                left=dp[i-1];
            }
            if(i-2>=0){
                right=dp[i-2];
            }
            dp[i]=left+right;
        }
        return dp[n];
    }
}
