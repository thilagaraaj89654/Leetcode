class Solution {
    public int bulbSwitch(int n) {
        int k = 0;
        while ((k + 1) * (k + 1) <= n) k++;
        return k;
    }
}