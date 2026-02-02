import java.util.*;

public class Main {
    public static void main(String[] args) {
        String input = "3 0\r\n" + //
                        "3\r\n" + //
                        "COWOWCWCO\r\n" + //
                        "4\r\n" + //
                        "WCOCOWWCOCOW\r\n" + //
                        "6\r\n" + //
                        "COWCOWOWCOWCOWCOWC";

        Scanner sc = new Scanner(System.in);

        final int T = sc.nextInt();
        final int K = sc.nextInt();

        for (int t = 0; t < T; t++) {
            final int N = sc.nextInt();
            sc.nextLine();
            final String S = sc.nextLine();
            if (N % 2 == 1) {
                System.out.println(-1);
                continue;
            }

            String firstHalf = S.substring(0, 3*N/2);
            String secondHalf = S.substring(3*N/2, 3*N);
            
            ArrayList<Integer> cPos2ndHalf = new ArrayList<>();
            ArrayList<Integer> oPos2ndHalf = new ArrayList<>();
            ArrayList<Integer> wPos2ndHalf = new ArrayList<>();

            for (int i = 0; i < 3*N/2; i++) {
                char character = secondHalf.charAt(i);
                if (character == 'C') {
                    cPos2ndHalf.add(i);
                } else if (character == 'O') {
                    oPos2ndHalf.add(i);
                } else if (character == 'W') {
                    wPos2ndHalf.add(i);
                }
            }

            int[] matchingIndices = new int[3*N/2];

            for (int i = 0; i < 3*N/2; i++) {
                char character = firstHalf.charAt(i);
                if (character == 'C') {
                    matchingIndices[i] = cPos2ndHalf.get(0);
                    cPos2ndHalf.remove(0);
                } else if (character == 'O') {
                    matchingIndices[i] = oPos2ndHalf.get(0);
                    oPos2ndHalf.remove(0);
                } else if (character == 'W') {
                    matchingIndices[i] = wPos2ndHalf.get(0);
                    wPos2ndHalf.remove(0);
                }
            }

            int half = 3*N/2;

            boolean increasing = true;
            for (int i = 0; i < half - 1; i++) {
                if (matchingIndices[i+1] < matchingIndices[i]) { increasing = false; break; }
            }

            int[] operations = new int[3*N];

            if (increasing) {
                System.out.println(1);
                for (int i = 0; i < 3*N; i++) {
                    System.out.print(1);
                    if (i < 3*N-1) {
                        System.out.print(" ");
                    } 
                }
                System.out.println();
            } else {
                int maxRightIndex = -1;
                for (int i = 0; i < half; i++) {
                    int group;
                    if (matchingIndices[i] > maxRightIndex) { 
                        group = 1; 
                        maxRightIndex = matchingIndices[i]; 
                    } else { 
                        group = 2; 
                    }
                    operations[i] = group;
                    operations[half + matchingIndices[i]] = group;
                }
                System.out.println(2);
                for (int i = 0; i < 3*N; i++) {
                    System.out.print(operations[i]);
                    if (i < 3*N-1) {
                        System.out.print(" ");
                    } 
                }
                System.out.println();
            }
        }
    }
}