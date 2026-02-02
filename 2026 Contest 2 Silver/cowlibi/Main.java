import java.util.*;
import java.io.*;

public class Main {
    static final int JOHN = 0;
    static final int NHOJ = 1;
    static Cow[] permutation;
    static int[] cowTypes;
    static boolean possible;

    static class Cow {
        int id;
        char leftClaim;
        char rightClaim;
        public Cow(int id, char l, char r) {
            this.id = id;
            this.leftClaim = l;
            this.rightClaim = r;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNext()) return;

        final int T = sc.nextInt();
        final int C = sc.nextInt();

        for (int t = 0; t < T; t++) {
            final int N = sc.nextInt();
            String leftStr = sc.next();
            String rightStr = sc.next();
            char[] leftClaims = leftStr.toCharArray();
            char[] rightClaims = rightStr.toCharArray();

            List<Cow> SameSame = new ArrayList<>(); 
            List<Cow> SameDifferent = new ArrayList<>();
            List<Cow> DifferentSame = new ArrayList<>(); 
            List<Cow> DifferentDifferent = new ArrayList<>();

            for (int i = 0; i < N; i++) {
                Cow cow = new Cow(i + 1, leftClaims[i], rightClaims[i]);
                boolean leftSame = (leftClaims[i] == 'J');
                boolean rightSame = (rightClaims[i] == 'J');

                if (leftSame && rightSame) SameSame.add(cow);
                else if (leftSame && !rightSame) SameDifferent.add(cow);
                else if (!leftSame && rightSame) DifferentSame.add(cow);
                else if (!leftSame && !rightSame) DifferentDifferent.add(cow);
            }

            possible = true;
            if (SameDifferent.size() != DifferentSame.size()) {
                possible = false;
            }
            if ((SameDifferent.size() + DifferentDifferent.size()) % 2 != 0) {
                possible = false;
            }
            if (possible && SameDifferent.size() == 0) {
                 if (SameSame.size() > 0 && DifferentDifferent.size() > 0) {
                     possible = false;
                 }
            }

            if (!possible) {
                System.out.println("NO");
                continue;
            }
            System.out.println("YES");
            if (C == 0) continue; 

            permutation = new Cow[N];
            List<Cow> construction = new ArrayList<>();

            if (SameDifferent.size() == 0) {
                if (SameSame.size() > 0) {
                    construction.addAll(SameSame);
                } else {
                    construction.addAll(DifferentDifferent);
                }
            } else {
                construction.add(SameDifferent.remove(0));
                construction.addAll(DifferentDifferent);
                construction.add(DifferentSame.remove(0));
                construction.addAll(SameSame);
                for (int i = 0; i < SameDifferent.size(); i++) {
                    construction.add(SameDifferent.get(i));
                    construction.add(DifferentSame.get(i));
                }
            }

            for(int i=0; i < N; i++) {
                permutation[i] = construction.get(i);
            }

            int[] finalAffiliation = new int[N+1]; 
            int currentAffiliation = JOHN;
            finalAffiliation[permutation[0].id] = currentAffiliation;

            for (int i = 0; i < N - 1; i++) {
                Cow currentCow = permutation[i];
                Cow nextCow = permutation[i+1];

                if (currentCow.rightClaim == 'J') {
                } else {
                    currentAffiliation = 1 -currentAffiliation;
                }
                finalAffiliation[nextCow.id] = currentAffiliation;
            }

            for (int i = 0; i < N; i++) {
                System.out.print(permutation[i].id);
                if (i != N-1) {
                    System.out.print(" ");
                }
            }
            System.out.println();

            for (int i = 1; i <= N; i++) {
                if (finalAffiliation[i] == JOHN) {
                    System.out.print('J');
                } else {
                    System.out.print('N');
                }
            }
            System.out.println();
        }
    }
}