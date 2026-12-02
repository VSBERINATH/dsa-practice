/*
LeetCode 1235 - Maximum Profit in Job Scheduling (Hard)
Topic: Scheduling / intervals (sort + DP). Solved while doing Striver greedy, Step 12.
Link: https://leetcode.com/problems/maximum-profit-in-job-scheduling/

Problem:
Job i runs from startTime[i] to endTime[i] and pays profit[i]. You can't do two
jobs at the same time, but a job may start at the exact time another ends.
Return the max total profit.

Why greedy is not enough:
In N Meetings in One Room every meeting is worth 1, so "pick the one that ends
first" works. Here jobs pay different amounts, so one long job can beat two
short ones. We must try both choices -> DP.

Idea (sort + DP):
- Sort jobs by end time.
- dp[i] = best profit using the first i jobs.
- For job i: skip it -> dp[i-1]
             take it -> its profit + dp[j], where j = number of earlier jobs
                        that end at or before it starts (no overlap).
- dp[i] = max(take, skip).

Example: start = [1,2,3,3], end = [3,4,5,6], profit = [50,10,40,70]
Take (1-3, 50) + (3-6, 70) = 120.

Complexity: Time O(n^2) worst case (the while loop walks back to find j),
Space O(n). Faster: find j with binary search -> O(n log n).
*/
import java.util.*;

class Solution {
    class Job {
        int start, end, profit;
        Job(int s, int e, int p) { start = s; end = e; profit = p; }
    }

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        List<Job> jobs = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            jobs.add(new Job(startTime[i], endTime[i], profit[i]));
        }
        jobs.sort((a, b) -> a.end - b.end);
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            Job cur = jobs.get(i - 1);
            int j = i - 1;
            while (j > 0 && jobs.get(j - 1).end > cur.start) {
                j--;
            }

            int take = cur.profit + dp[j];
            int skip = dp[i - 1];
            dp[i] = Math.max(take, skip);
        }
        return dp[n];
    }
}
