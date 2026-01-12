import java.util.*;

public class Main {
    public static void main(String[] args) {
        String input = "4 2\n" + //
                        "3\n" + //
                        "2 2 11\n" + //
                        "3 4 3\n" + //
                        "3 1 100";

        Scanner sc = new Scanner(System.in);

        final int N = sc.nextInt();
        final int K = sc.nextInt();

        int[][] grid = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                grid[i][j] = 0;
            }
        }

        int[][] squareSums = new int[N-K+1][N-K+1];
        for (int i = 0; i < N-K+1; i++) {
            for (int j = 0; j < N-K+1; j++) {
                squareSums[i][j] = 0;
            }
        }

        final int Q = sc.nextInt();

        final int[][] updates = new int[Q][3];

        for (int i = 0; i < Q; i++) {
            updates[i][0] = sc.nextInt()-1;
            updates[i][1] = sc.nextInt()-1;
            updates[i][2] = sc.nextInt();
        }

        int maxSum = 0;

        for (int i = 0; i < Q; i++) {
            int temp = grid[updates[i][0]][updates[i][1]];
            grid[updates[i][0]][updates[i][1]] = updates[i][2];
            int change = grid[updates[i][0]][updates[i][1]] - temp;

            int updateRowStart = Math.max(0, updates[i][0] - K + 1);
            int updateColStart = Math.max(0, updates[i][1] - K + 1);
            int M = N - K + 1;
            int updateRowEnd = Math.min(updates[i][0], M - 1);
            int updateColEnd = Math.min(updates[i][1], M - 1);

            for (int a = updateRowStart; a <= updateRowEnd; a++) {
                for (int b = updateColStart; b <= updateColEnd; b++) {
                    squareSums[a][b] += change;
                    maxSum = Math.max(squareSums[a][b], maxSum);
                }
            }

            System.out.println(maxSum);
        }

        
    }
}