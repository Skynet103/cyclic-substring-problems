import java.util.*;

public class Problem1 {

    public static int maxCyclicSubstringSum(String S) {
        int n = S.length();
        String T = S + S; // cyclic handle
        
        Set<Character> set = new HashSet<>();
        int left = 0;
        int currentSum = 0;
        int maxSum = 0;

        for (int right = 0; right < T.length(); right++) {
            char ch = T.charAt(right);

            // remove duplicates
            while (set.contains(ch)) {
                char leftChar = T.charAt(left);
                set.remove(leftChar);
                currentSum -= (leftChar - 'a' + 1);
                left++;
            }

            // add current char
            set.add(ch);
            currentSum += (ch - 'a' + 1);

            // ensure window size ≤ n
            while (right - left + 1 > n) {
                char leftChar = T.charAt(left);
                set.remove(leftChar);
                currentSum -= (leftChar - 'a' + 1);
                left++;
            }

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.next();
        System.out.println(maxCyclicSubstringSum(S));
        sc.close();
    }
}