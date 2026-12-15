class Solution {
    public List<Integer> circularPermutation(int n, int start) {
        List<Integer> ans = new ArrayList<>();
        int limit = 1 << n;
        int idx = -1;
        for (int i = 0; i < limit; i++) {
            int gray = i ^ (i >> 1);
            if (gray == start) idx = i;
            ans.add(gray);
        }
        int ptr1 = 0, ptr2 = idx;
        while (ptr1 < ptr2) {
            Collections.swap(ans, ptr1, ptr2);
            ptr1++; ptr2--;
        }
        ptr1 = idx + 1; ptr2 = ans.size() - 1;
        while (ptr1 < ptr2) {
            Collections.swap(ans, ptr1, ptr2);
            ptr1++; ptr2--;
        }
        return ans;
    }
}