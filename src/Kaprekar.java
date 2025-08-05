package programs;

import java.util.Scanner;

public class Kaprekar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sq = n * n;
        boolean found = false;

        String sqstr = Integer.toString(sq);
        for (int i = 1; i < sqstr.length(); i++) {
            String leftstr = sqstr.substring(0, i);
            String rightstr = sqstr.substring(i);

            int left = Integer.parseInt(leftstr);
            int right = Integer.parseInt(rightstr);

            if (right != 0 && left + right == n) {
                found = true;
                break;
            }
        }

        // Check for single-digit Kaprekar number (like 1, 9)
        if (n == 1) {
            found = true;
        }

        if (found) {
            System.out.println(n + " is a Kaprekar number.");
        } else {
            System.out.println(n + " is not a Kaprekar number.");
        }

        sc.close();
    }
}
