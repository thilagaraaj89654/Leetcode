import java.math.BigInteger;

class Solution {
    private boolean isRedundant(long m1, long b1, long m2, long b2, long m3, long b3) {
        BigInteger lhs = BigInteger.valueOf(b2 - b1).multiply(BigInteger.valueOf(m2 - m3));
        BigInteger rhs = BigInteger.valueOf(b3 - b2).multiply(BigInteger.valueOf(m1 - m2));
        return lhs.compareTo(rhs) >= 0;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefN = new long[n + 1];
        long[] prefC = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefN[i + 1] = prefN[i] + nums[i];
            prefC[i + 1] = prefC[i] + cost[i];
        }

        long totalC = prefC[n];
        long[] dqM = new long[n + 1];
        long[] dqB = new long[n + 1];
        int head = 0, tail = 0;
        dqM[tail] = 0;
        dqB[tail] = 0;
        tail++;

        long dp = 0;
        for (int r = 1; r <= n; r++) {
            long x = prefN[r] + k;
            while (tail - head >= 2 && dqM[head] * x + dqB[head] >= dqM[head + 1] * x + dqB[head + 1]) {
                head++;
            }
            dp = prefN[r] * prefC[r] + (long) k * totalC + dqM[head] * x + dqB[head];

            long candM = -prefC[r];
            long candB = dp;
            while (tail - head >= 2 && isRedundant(
                dqM[tail - 2], dqB[tail - 2],
                dqM[tail - 1], dqB[tail - 1],
                candM, candB
            )) {
                tail--;
            }
            dqM[tail] = candM;
            dqB[tail] = candB;
            tail++;
        }
        return dp;
    }
}