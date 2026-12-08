class Solution {
    public int fib(int n) {
        int[] prefix = new int[n + 1];
        
        if (n == 0) { return 0; }
        else { prefix[1] = 1; }

        for (int i = 2; i <= n; i++) {
            prefix[i] = calc(prefix, i - 2, i - 1);
        }

        return prefix[n];
    }

    public int calc(int[] sums, int a, int b) {
        int c = sums[a] + sums[b];
        return c;
    }
}
