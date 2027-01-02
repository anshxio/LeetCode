class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return solve(0,arr,k,dp);
    }
    public int solve(int index,int[] arr, int k, int[] dp){
        if(index == arr.length){
            return 0;
        }
        if(dp[index] != -1){
            return dp[index];
        }
        int maxAns = Integer.MIN_VALUE;
        int maxi = Integer.MIN_VALUE;
        int len = 0;
        for(int j = index; j < Math.min(arr.length,index+k); j++){
            len++;
            maxi = Math.max(maxi, arr[j]);
            int sum = len * maxi + solve(j+1,arr,k,dp);
            maxAns = Math.max(maxAns,sum);
        }
        return dp[index] = maxAns;
    }
}