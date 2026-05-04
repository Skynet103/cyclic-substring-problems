import java.util.*;

public class Problem2 {

    public static int minOperations(int[] A, int K) {
        int n = A.length;

        // Special case: K = 0
        if (K == 0) {
            for (int i = 1; i < n; i++) {
                if (A[i] != A[0]) return -1;
            }
            return 0;
        }

        // Step 1: Check feasibility
        int remainder = A[0] % K;
        for (int x : A) {
            if (x % K != remainder) {
                return -1;
            }
        }

        // Step 2: Normalize
        int[] B = new int[n];
        for (int i = 0; i < n; i++) {
            B[i] = A[i] / K;
        }

        // Step 3: Sort
        Arrays.sort(B);

        // Step 4: Median
        int median = B[n / 2];

        // Step 5: Count operations
        int operations = 0;
        for (int x : B) {
            operations += Math.abs(x - median);
        }

        return operations;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] A = new int[N];

        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }

        int K = sc.nextInt();

        System.out.println(minOperations(A, K));
        sc.close();
    }
}