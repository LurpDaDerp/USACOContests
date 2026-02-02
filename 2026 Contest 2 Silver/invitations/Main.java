import java.util.*;
import java.io.*;

public class Main {
    static int N, C;
    static int[] peopleNeeded;
    static int[] currentCounts;
    static int[] assignment;
    static PriorityQueue<Integer>[] heaps;
    static long totalRankSum = 0;  

    public static void main(String[] args) {
        String input = "6 10\r\n" + //
                        "5 6 4 1 3 3 3 6 5 3\r\n" + //
                        "1 4 6 5 2 3\r\n" + //
                        "1 9\r\n" + //
                        "5 4 3 9 5 10\r\n" + //
                        "10 6 2 10 1 7 8 3 9 4 5\r\n" + //
                        "10 4 5 3 1 2 9 10 6 7 8\r\n" + //
                        "2 3 1\r\n" + //
                        "8 1 9 7 4 3 10 6 2";
        
        Scanner sc = new Scanner(System.in);

        N = sc.nextInt();
        C = sc.nextInt();

        peopleNeeded = new int[C + 1];
        for (int i = 1; i <= C; i++) {
            peopleNeeded[i] = sc.nextInt();
        }

        int[] orderOfLeaving = new int[N];
        for (int i = 0; i < N; i++) {
            orderOfLeaving[i] = sc.nextInt();
        }

        currentCounts = new int[C + 1];
        assignment = new int[N + 1]; 
        heaps = new PriorityQueue[C + 1];
        for (int i = 1; i <= C; i++) {
            heaps[i] = new PriorityQueue<>();
        }

        for (int rank = 1; rank <= N; rank++) {
            int numCriteria = sc.nextInt(); 
            for (int k = 0; k < numCriteria; k++) {
                int criterionId = sc.nextInt();
                heaps[criterionId].add(rank);
            }
        }

        for (int c = 1; c <= C; c++) {
            repair(c);
        }

        System.out.println(totalRankSum);

        for (int i = 0; i < N - 1; i++) {
            int personLeaving = orderOfLeaving[i];
            int currentSatisifiedCriterion = assignment[personLeaving];
            assignment[personLeaving] = -1;

            if (currentSatisifiedCriterion > 0) {
                currentCounts[currentSatisifiedCriterion]--;
                totalRankSum -= personLeaving;
                repair(currentSatisifiedCriterion);
            }
            System.out.println(totalRankSum);
        }
    }

    public static void repair(int c) {
        while (currentCounts[c] < peopleNeeded[c] && !heaps[c].isEmpty()) {
            int candidate = heaps[c].peek();
            int status = assignment[candidate];

            if (status == -1 || status == c) {
                heaps[c].poll(); 
                continue;
            }

            if (status != 0 && status < c) {
                heaps[c].poll();
                continue;
            }

            heaps[c].poll();

            if (status == 0) {
                assignment[candidate] = c;
                currentCounts[c]++;
                totalRankSum += candidate;
            } 
            else { 
                int oldSatisifiedCriterion = status;
                currentCounts[oldSatisifiedCriterion]--;
                assignment[candidate] = c;
                currentCounts[c]++;
                repair(oldSatisifiedCriterion);
            }
        }
    }
}