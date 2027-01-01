class Solution {
    public int minCut(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        Arrays.fill(dp, 0);
        dp[n] = 0;
        for (int i = n - 1; i >= 0; i--) {
            int minPart = Integer.MAX_VALUE;
            for (int j = i; j < n; j++) {
                if (isPalindrome(i, j, s)) {
                    int cost = 1 + dp[j+1];
                    minPart = Math.min(cost, minPart);
                }
            }
            dp[i] = minPart;
        }
        return dp[0] - 1;
    }
    public boolean isPalindrome(int i, int j, String s) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}