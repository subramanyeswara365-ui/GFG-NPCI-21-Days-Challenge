# Day 04 – Minimum Subsets

📅 **Date:** 29 December 2026  
🏷️ **Platform:** GeeksforGeeks × NPCI  
📊 **Difficulty:** Easy  
⭐ **Points:** 2  
💻 **Language:** Java

---

## 1. Problem Understanding

Given an integer array `arr[]`, divide its elements into the minimum number of subsets such that no subset contains duplicate elements.

Each subset must contain only distinct elements.

The objective is to find the minimum number of subsets required to distribute all array elements.

## 2. Examples

**Example 1:**

Input:
```text
arr = [1, 2, 3, 4]
```

Output:
```text
1
```

Explanation:

All elements are distinct, so the entire array can be placed into a single subset:

`[1, 2, 3, 4]`

**Example 2:**

Input:
```text
arr = [1, 2, 3, 3]
```

Output:
```text
2
```

Explanation:

The element `3` appears twice, so at least two subsets are required.

One valid partition is:

- Subset 1: [1, 2, 3]
- Subset 2: [3]

Therefore, the minimum number of subsets is 2.

## 3. Brute Force Approach

A straightforward approach is to repeatedly distribute elements into subsets while ensuring that no subset contains duplicate elements.

For each element:
1. Check the existing subsets.
2. Place it into a subset where it does not already exist.
3. If no suitable subset is available, create a new subset.
4. Continue until all elements are distributed.

The goal is to minimize the number of subsets.

This approach requires maintaining and checking multiple subsets and is less efficient than the frequency-counting approach.

## 4. Optimal Approach – HashMap (Frequency Counting)

**Key Concept:** HashMap + Frequency Counting.

The minimum number of subsets required is equal to the maximum frequency of any element in the array.

**Why?**

If an element appears `k` times, it cannot appear more than once in the same subset. Therefore, at least `k` subsets are necessary.

All other elements can be distributed among these subsets without creating duplicates.

**Steps:**

1. Create a HashMap to store the frequency of each element.
2. Traverse the array.
3. Increase the frequency of each element.
4. Track the maximum frequency.
5. Return the maximum frequency as the answer.

## 5. Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time Complexity | O(n) | Traverse the array and update frequencies |
| Auxiliary Space | O(n) | HashMap stores distinct elements |

Here, `n` represents the number of elements in the array.

## 6. Java Solution

See `Solution.java` in this folder.

## 7. Learning Resources

### Theory
- GeeksforGeeks – HashMap in Java: https://www.geeksforgeeks.org/java/java-util-hashmap-in-java-with-examples/
- GeeksforGeeks – Frequency Counting: https://www.geeksforgeeks.org/counting-frequencies-of-array-elements/
- GeeksforGeeks – Greedy Algorithms: https://www.geeksforgeeks.org/greedy-algorithms/

### Video Learning
- YouTube – HashMap in Java: https://www.youtube.com/results?search_query=HashMap+in+Java+explained
- YouTube – Frequency Counting in Arrays: https://www.youtube.com/results?search_query=Frequency+Counting+in+Arrays+Java
- YouTube – Minimum Subsets GFG: https://www.youtube.com/results?search_query=Minimum+Subsets+GeeksforGeeks

## 8. Submission Result

- Status: Solved ✅
- Difficulty: Easy
- Accuracy: 87.13%
- Points: 2

---

**Day 04 Completed! 🚀**

Consistency is built one problem at a time.
