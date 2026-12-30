class Solution {
    public int maxCoins(int[] nums) {
        int[] arr = new int[nums.length + 2];
        int[][] dp = new int[nums.length + 2][nums.length + 2];
        arr[0] = 1;
        arr[nums.length + 1] =1;

        for(int i = 0; i< nums.length; i++){
            arr[i+1] = nums[i];
        }

        for(int[] num: dp){
            Arrays.fill(num, -1);
        } 

        return solve(1,nums.length,arr,dp);      
    }
    public int solve(int i, int j ,int[] nums,int[][]dp){
        if(i > j){
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int max = Integer.MIN_VALUE;
        for(int k = i; k <= j; k++){
            int left = solve(i,k-1, nums, dp);
            int right = solve(k+1,j, nums,dp);
            int cost = nums[i-1]*nums[k]*nums[j+1];
            int totalCost = left+right+cost;

            max = Math.max(totalCost,max);
        }
        return dp[i][j] = max;
    }
}