import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        
        String line = br.readLine();
        if (line == null) return;
        st = new StringTokenizer(line);
        int N = Integer.parseInt(st.nextToken());

        int[] array = new int[N];
        
        for (int i = 0; i < N; i++) {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            array[i] = Integer.parseInt(st.nextToken());
        }

        int[] sorted = array.clone();
        Arrays.sort(sorted);
        int uniqueCount = 0;
        for (int i = 0; i < N; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[uniqueCount++] = sorted[i];
            }
        }
        
        for (int i = 0; i < N; i++) {
            array[i] = Arrays.binarySearch(sorted, 0, uniqueCount, array[i]);
        }
        
        int totalDistinct = uniqueCount;
        
        int[] circle = new int[3 * N];
        for (int i = 0; i < N; i++) {
            circle[i] = array[i];
            circle[i + N] = array[i];
            circle[i + 2 * N] = array[i];
        }

        int[] rMin = new int[2 * N];
        Arrays.fill(rMin, -1);
        
        int[] counts = new int[totalDistinct]; 
        int currentDistinct = 0;
        int right = 0;

        for (int left = 0; left < 2 * N; left++) {
            while (currentDistinct < totalDistinct && right < 3 * N) {
                int val = circle[right];
                if (counts[val] == 0) currentDistinct++;
                counts[val]++;
                right++;
            }

            if (currentDistinct == totalDistinct) {
                rMin[left] = right - 1; 
            } else {
                rMin[left] = -1;
            }

            int leftVal = circle[left];
            counts[leftVal]--;
            if (counts[leftVal] == 0) currentDistinct--;
        }
        
        int[] finalAns = new int[N];
        Arrays.fill(finalAns, Integer.MAX_VALUE);

        Deque<Integer> q1 = new ArrayDeque<>(); 
        Deque<Integer> q2 = new ArrayDeque<>(); 
        int leftPointer = 0; 

        for (int i = 0; i < 2 * N; i++) {
            while (leftPointer <= i) {
                int r = rMin[leftPointer];
                if (r != -1) {
                    int goLeftFirstCost = r - 2 * leftPointer;
                    while (!q1.isEmpty()) {
                        int backL = q1.peekLast();
                        int backCost = rMin[backL] - 2 * backL;
                        if (backCost >= goLeftFirstCost) q1.pollLast();
                        else break;
                    }
                    q1.addLast(leftPointer);
                    
                    int goRightFirstCost = 2 * r - leftPointer;
                    while (!q2.isEmpty()) {
                        int backL = q2.peekLast();
                        int backCost = 2 * rMin[backL] - backL;
                        if (backCost >= goRightFirstCost) q2.pollLast();
                        else break;
                    }
                    q2.addLast(leftPointer);
                }
                leftPointer++;
            }
            
            while (!q1.isEmpty() && rMin[q1.peekFirst()] < i) q1.pollFirst();
            while (!q2.isEmpty() && rMin[q2.peekFirst()] < i) q2.pollFirst();
            
            int currentCost = Integer.MAX_VALUE;
            
            if (!q1.isEmpty()) {
                int bestLeft = q1.peekFirst();
                currentCost = Math.min(currentCost, (rMin[bestLeft] - 2 * bestLeft) + i);
            }
            
            if (!q2.isEmpty()) {
                int bestLeft = q2.peekFirst();
                currentCost = Math.min(currentCost, (2 * rMin[bestLeft] - bestLeft) - i);
            }
            
            if(currentCost != Integer.MAX_VALUE) {
                finalAns[i % N] = Math.min(finalAns[i % N], currentCost);
            }
        }

        int[] oneWayCounts = new int[totalDistinct];
        int oneWayDistinct = 0;
        int L = 0;

        for (int i = 0; i < 2 * N; i++) {
            int val = circle[i];
            if (oneWayCounts[val] == 0) oneWayDistinct++;
            oneWayCounts[val]++;

            if (oneWayDistinct == totalDistinct) {
                while (L <= i) {
                    int leftVal = circle[L];
                    if (oneWayCounts[leftVal] > 1) {
                        oneWayCounts[leftVal]--;
                        L++;
                    } else {
                        break;
                    }
                }
                finalAns[i % N] = Math.min(finalAns[i % N], i - L);
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < N; i++) {
            sb.append(finalAns[i]);
            if (i != N-1) {
                sb.append(" ");
            } 
        }
        System.out.println(sb.toString());
    }
}