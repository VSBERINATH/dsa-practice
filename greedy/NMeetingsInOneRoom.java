/*
GfG - N Meetings in One Room / Activity Selection (Easy)
Topic: Greedy (Striver A2Z, Step 12)
Link: https://www.geeksforgeeks.org/problems/n-meetings-in-one-room-1587115620/1
(GfG now opens it as "Activity Selection".)
Closest LeetCode problem: 435. Non-overlapping Intervals.

Problem:
start[i] and finish[i] are the start and end times of meeting i. There is only
one room, so meetings can't overlap. A meeting can start only AFTER the last
one ended (start > previous end, not equal). Return the max number of meetings.

Idea (greedy):
Always pick the meeting that ENDS first. It frees the room as early as possible,
so it leaves the most time for the rest.
- Put the indexes in an array and sort them by finish time.
- Keep lastEnd = end time of the last meeting we picked.
- Go in order: if start > lastEnd, pick it (count++, lastEnd = its finish).

Why not sort by start time? A meeting that starts early but ends late can block
many short meetings. Ending early is what matters.

Example: start = [1,3,0,5,8,5], finish = [2,4,6,7,9,9]
Sorted by finish: (1,2) (3,4) (0,6) (5,7) (8,9) (5,9)
Pick (1,2) -> (3,4) -> skip (0,6) -> (5,7) -> (8,9) -> skip (5,9)  => 4

Complexity: Time O(n log n) (sort), Space O(n) (index array).
*/
import java.util.Arrays;

class Solution {
    public int activitySelection(int[] start, int[] finish) {
        int n = start.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;

        // sort meetings by finish time
        Arrays.sort(idx, (a, b) -> Integer.compare(finish[a], finish[b]));

        int count = 0;
        int lastEnd = -1; // no meeting picked yet
        for (int i : idx) {
            if (start[i] > lastEnd) {
                count++;
                lastEnd = finish[i];
            }
        }
        return count;
    }
}
