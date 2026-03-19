import java.util.*;

public class cau4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap n va k: ");
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] A = new int[n];
        System.out.print("Nhap day so: ");
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }

        List<Integer> result = longestSubsequence(A, k);

        if (result.isEmpty()) {
            System.out.println("No solution");
        } else {
            for (int x : result) {
                System.out.print(x + " ");
            }
            System.out.println();
        }

        sc.close();
    }

    public static List<Integer> longestSubsequence(int[] A, int k) {
        int n = A.length;

        int[] dp = new int[k + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        int[] prev = new int[k + 1];
        int[] usedIndex = new int[k + 1];

        Arrays.fill(prev, -1);
        Arrays.fill(usedIndex, -1);

        for (int i = 0; i < n; i++) {
            for (int s = k; s >= A[i]; s--) {
                if (dp[s - A[i]] != -1 && dp[s - A[i]] + 1 > dp[s]) {
                    dp[s] = dp[s - A[i]] + 1;
                    prev[s] = s - A[i];
                    usedIndex[s] = i;
                }
            }
        }

        List<Integer> res = new ArrayList<>();
        if (dp[k] == -1) return res;

        int cur = k;
        while (cur > 0) {
            int idx = usedIndex[cur];
            res.add(A[idx]);
            cur = prev[cur];
        }

        Collections.reverse(res);
        return res;
    }
}