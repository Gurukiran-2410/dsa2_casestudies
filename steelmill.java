public class steelmill {

    public static void main(String[] args) {

        int[] price = {0, 1, 5, 8, 9, 10, 17, 17, 20, 24, 30};

        int n = 10;

        int[] dp = new int[n + 1];

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            int maxProfit = price[i];

            for (int j = 1; j < i; j++) {
                maxProfit = Math.max(maxProfit,
                        price[j] + dp[i - j]);
            }

            dp[i] = maxProfit;
        }

        System.out.println("Maximum Revenue: " + dp[n]);

        System.out.println("\nDP Table:");

        for (int i = 0; i <= n; i++) {
            System.out.println("dp[" + i + "] = " + dp[i]);
        }
    }
}