# Day 02 – Lexicographically Largest Bitonic Sequence

📅 **Date:** 28 December 2026  
🏷️ **Platform:** GeeksforGeeks × NPCI  
📊 **Difficulty:** Easy  
💻 **Language:** Java

---

## 1. Problem Understanding

Given three integers `n`, `l`, and `r`, construct the lexicographically largest bitonic sequence of length `n`, where every element lies within the range `[l, r]`.

A bitonic sequence:
- First strictly increases.
- Then strictly decreases.
- Contains exactly one peak element.
- Both increasing and decreasing parts must have at least two elements, including the common peak.

If no valid sequence is possible, return `[-1]`.

## 2. Example

**Input:**
```text
n = 5, l = 3, r = 10
```

**Output:**
```text
[9, 10, 9, 8, 7]
```

**Explanation:**

The sequence increases from 9 to 10 and then decreases to 7.

It is the lexicographically largest valid bitonic sequence.

## 3. Brute Force Approach

Generate possible strictly increasing and decreasing sequences within the given range, combine them around a common peak, and select the lexicographically largest valid sequence.

Check all possible arrangements and retain the best valid sequence.

- Time Complexity: Potentially exponential.
- Space Complexity: Depends on the generated sequences.

This is not suitable for large constraints.

## 4. Optimal Approach – Greedy Construction

**Idea:**

Construct the lexicographically largest valid bitonic sequence by choosing the largest possible starting elements while preserving enough elements for the decreasing part.

Steps:

1. Calculate the maximum possible sequence length.
2. If `n` exceeds the maximum possible length, return `[-1]`.
3. Determine the number of elements in the increasing part.
4. Construct the increasing sequence.
5. Construct the decreasing sequence from the peak.
6. Return the resulting array.

## 5. Complexity Analysis

| Complexity | Value |
|---|---|
| Time Complexity | O(n) |
| Auxiliary Space | O(n) |

## 6. Java Solution

See `Solution.java` in this folder.

## 7. Learning Resources

### Theory
- GeeksforGeeks – Greedy Algorithms: https://www.geeksforgeeks.org/greedy-algorithms/
- GeeksforGeeks – Bitonic Sequence: https://www.geeksforgeeks.org/longest-bitonic-subsequence-dp-15/

### Video Learning
- YouTube – Bitonic Sequence: https://www.youtube.com/results?search_query=Bitonic+Sequence+DSA
- YouTube – Greedy Algorithms: https://www.youtube.com/results?search_query=Greedy+Algorithm+DSA

## 8. Submission Result

- Status: Solved ✅
- Difficulty: Easy

---

**Day 02 Completed! 🚀**
