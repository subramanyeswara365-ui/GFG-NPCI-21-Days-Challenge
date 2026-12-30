# Day 05 – Bridge and Torch

📅 **Date:** 30 December 2026  
🏷️ **Platform:** GeeksforGeeks × NPCI  
📊 **Difficulty:** Medium  
⭐ **Points:** 4  
💻 **Language:** Java

---

## 1. Problem Understanding

Given an array `times[]` representing the time taken by each person to cross a bridge, find the minimum total time required for everyone to cross.

There is only one torch, and the bridge can hold at most two people at a time.

**Rules:**
- At most two people can cross together.
- When two people cross together, they move at the slower person's speed.
- The torch must be brought back whenever necessary.
- Everyone must reach the other side of the bridge.

The objective is to minimize the total crossing time.

## 2. Examples

**Example 1:**

Input:
```text
times = [1, 2, 5, 8]
```

Output:
```text
15
```

Explanation:

1. Persons taking 1 and 2 minutes cross. Time = 2.
2. Person taking 1 minute returns. Time = 1.
3. Persons taking 5 and 8 minutes cross. Time = 8.
4. Person taking 2 minutes returns. Time = 2.
5. Persons taking 1 and 2 minutes cross again. Time = 2.

Total time = 2 + 1 + 8 + 2 + 2 = **15 minutes**.

**Example 2:**

Input:
```text
times = [10, 20, 30]
```

Output:
```text
60
```

Explanation:

The fastest person takes 10 minutes to return the torch, while the other two cross together in 30 minutes.

Total time = 10 + 20 + 30 = **60 minutes**.

## 3. Brute Force Approach

Use recursion or backtracking to explore all possible valid crossing arrangements.

**Steps:**

1. Represent the people on both sides of the bridge.
2. Try every possible pair or individual crossing with the torch.
3. Track the total time taken.
4. Explore all valid return and forward movements.
5. Find the minimum total time among all possible arrangements.

**Complexity:**
- Time Complexity: Exponential in the number of people.
- Auxiliary Space: Depends on the recursion depth and explored states.

This approach becomes inefficient for larger inputs.

## 4. Optimal Approach – Greedy Algorithm

**Key Concept:** Sorting + Greedy Strategy.

First, sort the crossing times in ascending order.

Let:
- `a` = Fastest person.
- `b` = Second fastest person.
- `y` = Second slowest person.
- `z` = Slowest person.

For every group of four or more remaining people, compare two strategies.

### Strategy 1: Fastest two help the slowest two

1. `a` and `b` cross.
2. `a` returns.
3. `y` and `z` cross.
4. `b` returns.

Cost = `a + 2b + z`

### Strategy 2: Fastest person escorts each slow person

1. `a` and `z` cross.
2. `a` returns.
3. `a` and `y` cross.
4. `a` returns.

Cost = `2a + y + z`

Choose the strategy with the minimum cost.

**Steps:**

1. Sort the array.
2. While more than three people remain, calculate both strategies.
3. Add the minimum strategy cost to the total.
4. Reduce the remaining number of people by two.
5. Handle the final three, two or one people separately.
6. Return the minimum total crossing time.

## 5. Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time Complexity | O(n log n) | Sorting the crossing times |
| Auxiliary Space | O(log n) | Sorting stack space; loop uses O(1) extra space |

## 6. Java Solution

See `Solution.java` in this folder.

## 7. Learning Resources

### Theory
- GeeksforGeeks – Greedy Algorithms: https://www.geeksforgeeks.org/greedy-algorithms/
- GeeksforGeeks – Sorting Algorithms: https://www.geeksforgeeks.org/sorting-algorithms/
- GeeksforGeeks – Recursion: https://www.geeksforgeeks.org/recursion/

### Video Learning
- YouTube – Bridge and Torch Problem: https://www.youtube.com/results?search_query=Bridge+and+Torch+Problem+Greedy+Algorithm
- YouTube – Greedy Algorithms Explained: https://www.youtube.com/results?search_query=Greedy+Algorithm+DSA+explained
- YouTube – Bridge and Torch GFG Solution: https://www.youtube.com/results?search_query=Bridge+and+Torch+GeeksforGeeks+solution

## 8. Submission Result

- Status: Solved ✅
- Difficulty: Medium
- Accuracy: 80.18%
- Points: 4

---

**Day 05 Completed! 🚀**

Keep solving. Keep learning. Stay consistent!
