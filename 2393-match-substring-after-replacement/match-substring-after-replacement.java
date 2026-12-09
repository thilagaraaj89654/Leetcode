class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = sub.length(), words = (m + 63) / 64;
        long[][] place = new long[128][words];  // place[c]: where c stands in sub, as bits
        for (int j = 0; j < m; j++)
            place[sub.charAt(j)][j / 64] |= 1L << j;
        long[][] fits = new long[128][];  // fits[ch]: the places of sub where ch is accepted
        for (int c = 0; c < 128; c++)
            fits[c] = place[c].clone();
        for (char[] p : mappings)
            for (int w = 0; w < words; w++)
                fits[p[1]][w] |= place[p[0]][w];

        long[] state = new long[words];
        for (char ch : s.toCharArray()) {
            long carry = 1;  // a new attempt starts at bit 0
            for (int w = 0; w < words; w++) {
                long next = state[w] >>> 63;
                state[w] = (state[w] << 1 | carry) & fits[ch][w];  // bit j: the last j + 1 characters of s fit the first j + 1 of sub
                carry = next;
            }
            if ((state[(m - 1) / 64] >>> (m - 1) & 1) != 0)
                return true;
        }
        return false;
    }
}