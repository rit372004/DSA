package DynamicProgramming;

public class CountingTrees {

    public static int countBST(int n) {
       int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) { // total nodes in current BST
            //Ci -> BST (i nodes) -> dp[i]
            for (int j = 0; j <= i-1; j++) { // nodes in left subtree (0 to i - 1)
                int left = dp[j];
                int right = dp[i - j - 1]; // remaining nodes in right subtree
                dp[i] += left * right;
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(countBST(4));
    }
     
}
