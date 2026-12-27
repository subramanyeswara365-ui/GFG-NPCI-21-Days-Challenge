# Day 01 – Minimum Deques to Sort Array

📅 **Date:** 27 December 2026  
🏷️ **Platform:** GeeksforGeeks × NPCI  
📊 **Difficulty:** Medium  
⭐ **Points:** 4/4  
✅ **Test Cases Passed:** 1119/1119  
💻 **Language:** Java

---

## 1. Problem Understanding

Given an array of distinct integers, find the minimum number of deques required to arrange all elements in increasing order.

Rules:
- Process elements from left to right.
- Insert each element at the front or back of an existing deque, or create a new deque.
- Once inserted, an element cannot be moved or removed.
- Every deque must contain elements in increasing order.
- Concatenating the deques must produce the sorted array.

## 2. Example

**Input:**
```text
arr = [3, 6, 0, 9, 5, 4]
```

**Output:**
```text
2
```

**Explanation:**

The elements can be arranged into two deques:

- Deque 1: [0, 3]
- Deque 2: [4, 5, 6, 9]

Combining them produces the sorted array:

`[0, 3, 4, 5, 6, 9]`

Therefore, the minimum number of deques is 2.

## 3. Brute Force Approach

Try assigning each incoming element to every existing deque where it can be inserted at either end while maintaining increasing order. If no deque accepts it, create a new deque.

Explore the possible assignments and choose the arrangement using the minimum number of deques.

- Time Complexity: Exponential in the worst case.
- Space Complexity: Depends on the number of explored states.

This approach is inefficient for large inputs (n up to 10⁵).

## 4. Optimal Approach – Sorting + Index Mapping

**Idea:**

Instead of directly constructing deques, sort the original indices based on their corresponding array values.

Steps:

1. Create an Integer array containing the original indices.
2. Sort these indices according to the values in the input array.
3. Traverse the sorted indices.
4. Identify local peaks: an index greater than both its previous and next indices.
5. The minimum number of deques is the number of local peaks plus one.

**Why does it work?**

Each local peak represents an element whose original position is later than both adjacent elements in sorted-value order. Such peaks force separate deque boundaries. Counting these peaks and adding one gives the minimum number of deques.

## 5. Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time (T.C.) | O(n log n) | Sorting the original indices |
| Auxiliary Space (O.C.) | O(n) | Storing the Integer indices array |

## 6. Java Solution

See `Solution.java` in this folder.

## 7. Learning Resources

- **Concept:** Deque (Double Ended Queue)
- **Algorithm:** Sorting and Index Mapping
- **Important Pattern:** Local Peaks in a Permutation

### Theory
- GeeksforGeeks – Deque: https://www.geeksforgeeks.org/deque/
- GeeksforGeeks – Sorting: https://www.geeksforgeeks.org/sorting-algorithms/

### Video Learning
- YouTube – Minimum Deques to Sort Array: https://www.youtube.com/results?search_query=Minimum+Deques+to+Sort+Array+GFG
- YouTube – Deque Data Structure: https://www.youtube.com/results?search_query=Deque+Data+Structure+Java

## 8. Submission Result

- Status: Accepted ✅
- Accuracy: 100%
- Test Cases: 1119/1119
- Attempts: 1/1

---

**Day 01 Completed! 🚀**

One problem a day. Consistency over perfection.
