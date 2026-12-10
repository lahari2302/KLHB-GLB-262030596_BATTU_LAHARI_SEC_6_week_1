import java.util.Arrays;

public class ClosestPrimeNumbers {
    public static int[] closestPrimes(int left, int right) {
        boolean[] isPrime = new boolean[right + 1];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;

        if (right >= 1) {
            isPrime[1] = false;
        }

        for (int i = 2; (long) i * i <= right; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= right; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int prevPrime = -1;
        int minDiff = Integer.MAX_VALUE;
        int[] ans = {-1, -1};

        for (int num = Math.max(left, 2); num <= right; num++) {
            if (isPrime[num]) {
                if (prevPrime != -1) {
                    int diff = num - prevPrime;

                    if (diff < minDiff) {
                        minDiff = diff;
                        ans[0] = prevPrime;
                        ans[1] = num;

                        if (minDiff == 2) {
                            break;
                        }
                    }
                }

                prevPrime = num;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(closestPrimes(10, 19)));
    }
}