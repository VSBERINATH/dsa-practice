/*
GfG - Shortest Job First (Medium)
Topic: Greedy (Striver A2Z, Step 12)
Link: https://www.geeksforgeeks.org/problems/shortest-job-first/1

Problem:
bt[] holds the burst time of each process. Run them in Shortest Job First order
(non-preemptive, all arrive at time 0). Return the average waiting time,
rounded down to the nearest integer.

Idea (greedy):
Run the shortest job first, so short jobs don't wait behind long ones.
- Sort bt.
- Each job waits for the total time of all jobs before it.
- time = running total of burst times; add it to waitTime before adding the job.

Bug I fixed: I wrote time = bt[i]; it must be time += bt[i] (a running total).

Example: bt = [4,3,7,1,2] -> sorted [1,2,3,4,7]
waits = 0,1,3,6,10 -> total 20 -> 20/5 = 4

Complexity: Time O(n log n) (sort), Space O(1).
*/
import java.util.Arrays;

class Solution {
    static int solve(int bt[]) {
        Arrays.sort(bt);
        int time = 0, waitTime = 0;
        for (int i = 0; i < bt.length; i++) {
            waitTime += time;
            time += bt[i];
        }
        return waitTime / bt.length;
    }
}
