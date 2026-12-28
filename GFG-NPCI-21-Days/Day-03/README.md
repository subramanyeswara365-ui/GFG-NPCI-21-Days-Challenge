# Day 03 – Sum of Subarray Ranges

📅 **Date:** 28 December 2026  
🏷️ **Platform:** GeeksforGeeks × NPCI  
📊 **Difficulty:** Medium  
⭐ **Points:** 4  
💻 **Language:** Java

---

## 1. Problem Understanding

Given an integer array `arr[]`, find the sum of the ranges of all possible non-empty subarrays.

The range of a subarray is:

`Maximum element - Minimum element`

We need to calculate the sum of these ranges across every possible non-empty subarray.

## 2. Examples

**Example 1:**

Input:
```text
arr = [1, 2, 3]
```

Output:
```text
4
```

Explanation:

| Subarray | Range |
|---|---:|
| [1] | 0 |
| [2] | 0 |
| [3] | 0 |
| [1, 2] | 1 |
| [2, 3] | 1 |
| [1, 2, 3] | 2 |

Total = 0 + 0 + 0 + 1 + 1 + 2 = **4**.

**Example 2:**

Input:
```text
arr = [-32, 0, -2, 72]
```

Output:
```text
318
```

## 3. Brute Force Approach

Generate every possible non-empty subarray using two nested loops.

For each starting index:
1. Initialize the minimum and maximum with the first element.
2. Extend the subarray one element at a time.
3. Update the minimum and maximum.
4. Add `maximum - minimum` to the answer.

**Complexity:**
- Time Complexity: O(n²)
- Auxiliary Space: O(1)

This approach is better than recalculating the minimum and maximum from scratch for every subarray, but it is too slow for large inputs.

## 4. Optimal Approach – Monotonic Stack

**Key Concept:** Contribution Technique + Monotonic Stack.

Instead of calculating every subarray individually, calculate how many subarrays consider each element as their maximum and minimum.

**Formula:**

`Answer = Sum of all maximum contributions - Sum of all minimum contributions`

For each element:

`Contribution = arr[i] × left choices × right choices`

Where:
- Left choices = distance to the previous greater/smaller boundary.
- Right choices = distance to the next greater/smaller boundary.

**Steps:**

1. Use a monotonic stack to find previous and next greater boundaries.
2. Calculate the contribution of each element as a maximum.
3. Use another monotonic stack to find previous and next smaller boundaries.
4. Calculate the contribution of each element as a minimum.
5. Subtract the total minimum contribution from the total maximum contribution.

For duplicate elements, use consistent strict and non-strict comparisons so each subarray is counted exactly once.

## 5. Complexity Analysis

| Complexity | Value |
|---|---|
| Time Complexity | O(n) |
| Auxiliary Space | O(n) |

Each element is pushed and popped from the monotonic stacks at most once per traversal.

## 6. Java Solution

See `Solution.java` in this folder.

## 7. Learning Resources

### Theory
- GeeksforGeeks – Stack Data Structure: https://www.geeksforgeeks.org/stack-data-structure/
- GeeksforGeeks – Monotonic Stack: https://www.geeksforgeeks.org/introduction-to-monotonic-stack-2/
- GeeksforGeeks – Subarrays: https://www.geeksforgeeks.org/subarraysubstring-vs-subsequence-and-programs-to-generate-them/

### Video Learning
- YouTube – Sum of Subarray Ranges: https://www.youtube.com/results?search_query=Sum+of+Subarray+Ranges+Monotonic+Stack
- YouTube – Monotonic Stack Explained: https://www.youtube.com/results?search_query=Monotonic+Stack+DSA+Explained
- YouTube – Previous and Next Greater Elements: https://www.youtube.com/results?search_query=Previous+Next+Greater+Element+Monotonic+Stack

## 8. Submission Result

- Status: [Update after submission]
- Test Cases Passed: [Update]
- Points: [Update]

---

**Day 03 Completed! 🚀**

Keep solving. Keep learning. Stay consistent!
