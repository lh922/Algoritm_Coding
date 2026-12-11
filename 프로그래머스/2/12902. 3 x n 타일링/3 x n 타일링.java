class Solution {
    public int solution(int n) {
        int answer = 0;
        long[] dp = new long[n + 1];
        
        dp[0] = 1;
        dp[2] = 3;
        
        if(n % 2 != 0) return 1;
        
        //dp[n] = 4dp[n-2] - dp[n-4]
        for(int i = 4; i <= n; i += 2) {
            dp[i] = (4 * dp[i - 2] - dp[i - 4] + 1000000007) % 1000000007;
        }
        
        return (int) dp[n];
    }
}