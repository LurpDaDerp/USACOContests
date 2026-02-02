import java.util.*;

public class Main {
    public static void main(String[] args) {
    String input = "7\r\n" + //
                    "0 0 10 6 10\r\n" + //
                    "0 0 5 5 5\r\n" + //
                    "0 0 2 3 5\r\n" + //
                    "0 1 2 3 5\r\n" + //
                    "1 0 2 3 5\r\n" + //
                    "10 10 2 3 5\r\n" + //
                    "0 0 1 1000000000 1000000000";

        Scanner sc = new Scanner(System.in);

        final int T = sc.nextInt();
        
        for (int i = 0; i < T; i++) {
            final long A = sc.nextInt();
            final long B = sc.nextInt();
            final long cA = sc.nextInt();
            final long cB = sc.nextInt();
            final long fA = sc.nextInt();

            long curB = B % cB;
            long curA = A + (cA*(B - (B % cB))/cB);

            long aNeeded = Math.max(fA - curA, 0);
            if (aNeeded == 0) {
                System.out.println(aNeeded);
                continue;
            }

            long extrasNeeded = 0;

            if (cB >= cA) {
                if ((aNeeded)%cA == 0) {
                    extrasNeeded = cB*((aNeeded)/cA) - curB - cB;
                    extrasNeeded += cA-1 + cB;
                } else {
                    extrasNeeded = cB*((aNeeded)/cA) - curB;
                    extrasNeeded += fA - curA - cA*((aNeeded)/cA )- 1;
                    extrasNeeded += cB;
                }
            } else if (cB < cA) {
                extrasNeeded = aNeeded-1;
                extrasNeeded += cB;
            }
            System.out.println(extrasNeeded);
        }
    }
}