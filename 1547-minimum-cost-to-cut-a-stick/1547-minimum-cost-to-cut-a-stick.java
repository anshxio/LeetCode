class Solution {
    public int solve(int i, int j, int[] cuts, int[][] dp) {
        if (i > j) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int minCost = Integer.MAX_VALUE;
        for (int k = i; k <= j; k++) {

            int left = solve(i, k - 1, cuts, dp);
            int right = solve(k + 1, j, cuts, dp);
            int cost = cuts[j + 1] - cuts[i - 1];

            int totalCost = left + right + cost;
            minCost = Math.min(minCost, totalCost);
        }
        return dp[i][j] = minCost;
    }

    public int minCost(int n, int[] cuts) {

        int m = cuts.length;

        int[] arr = new int[m + 2];
        arr[0] = 0;
        arr[m + 1] = n;
        for (int i = 0; i < m; i++) {
            arr[i + 1] = cuts[i];
        }
        Arrays.sort(arr);
        int[][] dp = new int[m + 2][m + 2];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return solve(1, m, arr, dp);
    }
}