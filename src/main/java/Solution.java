class Solution {
    public int sumFourDivisors(int[] nums) {
        int res = 0;
        for (int x : nums) {
            res += div(x);
        }

        return res;
    }

    int div(int n) {
        int c = 0;
        int i = 1;
        int sum = 0;
        for (; i * i < n; i++) {
            if (n % i == 0) {
                c += 2;
                sum += i;
                sum += n / i;
            }
            if (c > 4) {
                return 0;
            }
        }

        c = i * i == n ? c + 1 : c;
        sum = i * i == n ? sum + i * i : sum;
        if (c == 4) {
            return sum;
        } else return 0;

    }
}