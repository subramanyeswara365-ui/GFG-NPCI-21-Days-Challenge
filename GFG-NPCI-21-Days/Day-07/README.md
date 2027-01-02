# Day 07 - Split into Sorted Subsequences

**Difficulty:** Medium  
**Platform:** GeeksforGeeks (NPCI 21 Days Challenge)  
**Company Tags:** Google  

## 🔗 Useful Links
- **Problem Link:** [Split into Sorted Subsequences - GeeksforGeeks](https://www.geeksforgeeks.org/problems/split-into-subsequences/1)
- **Editorial / Article:** [Minimum Number of Strictly Decreasing Subsequences - GeeksforGeeks](https://www.geeksforgeeks.org/dsa/minimum-number-of-strictly-decreasing-subsequences-1/)
- **YouTube Explanations:**
  - [Split into Sorted Subsequences | GFG POTD | LNDS | Binary Search (Java & C++)](https://www.youtube.com/watch?v=WG_WBt3jbMc)
  - [GFG POTD | Split into Sorted Subsequences | Greedy + Binary Search (Java, Hindi)](https://www.youtube.com/watch?v=ffI54cUeeP4)
  - [Split into Sorted Subsequences | upper_bound() | GFG POTD](https://www.youtube.com/watch?v=GZ30m7c8ihA)

## Problem Statement
Given an `arr[]` of integers, partition the array into the minimum number of subsequences such that every subsequence is **strictly decreasing**. Return the minimum number of subsequences required.

**Note:** A subsequence is formed by deleting zero or more elements from the array without changing the relative order of the remaining elements.

## Examples

### Example 1
- **Input:** `arr[] = [3, 5, 1, 2]`
- **Output:** `2`
- **Explanation:** We can split the array into two subsequences: `[3, 1]` and `[5, 2]`. Both are strictly decreasing subsequences.

### Example 2
- **Input:** `arr[] = [3, 3, 3]`
- **Output:** `3`
- **Explanation:** We need strictly decreasing subsequences, so 3 subsequences are required: `[3]`, `[3]`, and `[3]`.

## Constraints
- `1 ≤ arr.size() ≤ 10^5`
- `1 ≤ arr[i] ≤ 10^9`

## Best Approach (Greedy + Binary Search / Patience Sorting)
Maintain a sorted list `tails` representing the **last (smallest) element** of each strictly decreasing subsequence created so far.

1. For each element `current` in `arr`:
   - Use **Binary Search (`upper_bound`)** to find the first element in `tails` that is **strictly greater than `current`** (`tails.get(mid) > current`).
   - If such an element exists (`left < tails.size()`), replace `tails.set(left, current)` to greedily extend that subsequence while keeping its tail as large as possible for future smaller elements.
   - If no such element exists (`left == tails.size()`), append `current` to `tails` to start a new strictly decreasing subsequence.
2. The final size of `tails` is the minimum number of strictly decreasing subsequences required.

*(By Dilworth's Theorem, the minimum number of strictly decreasing subsequences needed to partition an array equals the length of its Longest Non-Decreasing Subsequence (LNDS).)*

## Complexity Analysis
- **Time Complexity:** `O(n log n)` — We iterate through `n` elements and perform a binary search on `tails` for each.
- **Space Complexity:** `O(n)` — In the worst case (a non-decreasing array), `tails` stores all `n` elements.
