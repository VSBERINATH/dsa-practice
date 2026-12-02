# Greedy

## What is a greedy algorithm?

At each step, pick the choice that looks best **right now**, and never go back to change it.
It works only when a good local choice also leads to the best final answer.

Common signs a problem is greedy:
- You can sort the input and handle items one by one.
- There is a clear "safest" or "cheapest" choice at each step.
- Keeping a resource (like a small cookie or a $5 bill) for later is never worse.

---

## 455. Assign Cookies (Easy)

Link: https://leetcode.com/problems/assign-cookies/

### Question

You are giving cookies to children. Each child has a greed factor (the smallest cookie size that makes them happy). Each cookie has a size. A child gets at most one cookie, and a cookie goes to at most one child. A child is happy only if the cookie size is greater than or equal to their greed factor.

Return the maximum number of happy children.

### Example (my own)

Greed = [1, 2, 3], cookies = [1, 1]
Only the child with greed 1 can be made happy, so the answer is 1.

### Approach

Greedy + two pointers: sort both arrays, then give each cookie to the least greedy child it can satisfy. See [AssignCookies.java](AssignCookies.java) for the code and explanation.

Complexity: O(n log n + m log m) time, O(1) extra space.

---

## 860. Lemonade Change (Easy)

Link: https://leetcode.com/problems/lemonade-change/

### Question

Each lemonade costs $5. Customers stand in a line and each pays with a $5, $10 or $20 bill. You start with no change. Return true if you can give every customer the correct change, otherwise false.

### Example (my own)

Bills = [5, 5, 10, 20]
- $5, $5 -> keep two $5
- $10 -> give one $5 back (now one $5, one $10)
- $20 -> give $10 + $5 back -> works, answer is true.

Bills = [5, 10, 10]
- The second $10 needs a $5, but we have none -> answer is false.

### Approach

Count only $5 and $10 bills ($20 is never given as change).
For a $20, give **$10 + $5 first**, and only use three $5 if there is no $10.
This is the greedy choice: a $5 bill is more flexible (it helps with both $10 and $20 change), so we save it.

See [LemonadeChange.java](LemonadeChange.java) for the code and explanation.

Complexity: O(n) time, O(1) space.

---

## Shortest Job First (GfG, Medium)

Link: https://www.geeksforgeeks.org/problems/shortest-job-first/1
(Not on LeetCode. Closest LeetCode problem: 1834. Single-Threaded CPU.)

### Question

bt[] holds the burst time of each process. All arrive at time 0. Run them in Shortest Job First order and return the average waiting time, rounded down.

### Example

bt = [4, 3, 7, 1, 2] -> sorted [1, 2, 3, 4, 7]
Waiting times: 0, 1, 3, 6, 10 -> total 20 -> 20 / 5 = 4.

### Approach

Sort, then keep a running total of time. Each job waits for the sum of all jobs before it.
Mistake I made: `time = bt[i]` instead of `time += bt[i]`.

See [ShortestJobFirst.java](ShortestJobFirst.java).

Complexity: O(n log n) time, O(1) space.

---

## N Meetings in One Room / Activity Selection (GfG, Easy)

Link: https://www.geeksforgeeks.org/problems/n-meetings-in-one-room-1587115620/1
(GfG now opens it as "Activity Selection". Closest LeetCode problem: 435. Non-overlapping Intervals.)

### Question

start[i] and finish[i] are the start and end times of meeting i. There is one room, so meetings can't overlap. The next meeting must start after the last one ended (start > end, not equal). Return the max number of meetings.

### Example

start = [1, 3, 0, 5, 8, 5], finish = [2, 4, 6, 7, 9, 9]
Sorted by finish: (1,2) (3,4) (0,6) (5,7) (8,9) (5,9)
Pick (1,2) -> (3,4) -> skip (0,6) -> (5,7) -> (8,9) -> skip (5,9) -> answer 4.

### Approach

Always pick the meeting that **ends first**. It frees the room earliest and leaves the most time for the rest.
Sort meeting indexes by finish time, keep `lastEnd`, and pick a meeting only if `start > lastEnd`.

See [NMeetingsInOneRoom.java](NMeetingsInOneRoom.java).

Complexity: O(n log n) time, O(n) space.

---

## 1235. Maximum Profit in Job Scheduling (Hard)

Link: https://leetcode.com/problems/maximum-profit-in-job-scheduling/

### Question

Job i runs from startTime[i] to endTime[i] and pays profit[i]. Jobs can't overlap, but one can start exactly when another ends. Return the max total profit.

### Example

start = [1, 2, 3, 3], end = [3, 4, 5, 6], profit = [50, 10, 40, 70]
Take (1-3, 50) and (3-6, 70) -> answer 120.

### Approach

Not pure greedy: in N Meetings every meeting is worth 1, but here jobs pay different amounts, so one long job can beat two short ones.
Sort by end time, then DP: `dp[i] = max(skip = dp[i-1], take = profit + dp[j])`, where j = jobs that end before this one starts.

See [MaxProfitJobScheduling.java](MaxProfitJobScheduling.java).

Complexity: O(n^2) worst case time (O(n log n) with binary search for j), O(n) space.
