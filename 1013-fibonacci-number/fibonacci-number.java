class Solution {
    int[] dp;

    int help(int n) {
        if (n <= 1) {
            return n;
        }
        if (dp[n] != 0) {
            return dp[n];
        }
        dp[n] = help(n - 1) + help(n - 2);
        return dp[n];
    }

    public int fib(int n) {
        dp = new int[n + 1];
        return help(n);
    }
}