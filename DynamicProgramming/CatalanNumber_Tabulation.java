package DynamicProgramming;

public class CatalanNumber_Tabulation {

<<<<<<< HEAD
    public static int catNum(int n) {   
=======
    public static int catNum(int n) {
>>>>>>> 4685356b6174723a09acc5fec68a38eb93fe70ef

        // Create Table
        int[] dp = new int[n + 1];

        // Initialize
        dp[0] = 1;
        dp[1] = 1;

        // Fill in Bottom Up: 
        for (int i = 2; i <= n; i++) { //Ci
            for (int j = 0; j <= i - 1; j++) {
                dp[i] += dp[j] * dp[i - j - 1]; //Ci = Cj * Ci-j-1
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(catNum(4)); 
    }
}