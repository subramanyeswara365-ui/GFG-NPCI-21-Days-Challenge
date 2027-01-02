# Day 08 - Subarrays with Max in Range

**Difficulty:** Medium  
**Platform:** GeeksforGeeks (NPCI 21 Days Challenge)

## Problem Statement
Given an integer array `arr[]` and two integers `l` and `r`, find the number of subarrays whose maximum element lies in the range `[l, r]` (inclusive).

## Examples

### Example 1
- **Input:** `arr[] = [1, 2, 3, 4, 5], l = 2, r = 5`
- **Output:** `14`
- **Explanation:** Valid subarrays are: `[2], [3], [4], [5], [1, 2], [2, 3], [3, 4], [4, 5], [1, 2, 3], [2, 3, 4], [3, 4, 5], [1, 2, 3, 4], [2, 3, 4, 5], [1, 2, 3, 4, 5]`.

### Example 2
- **Input:** `arr[] = [3, 1, 6, 4], l = 3, r = 6`
- **Output:** `9`
- **Explanation:** Valid subarrays are: `[3], [6], [4], [3, 1], [1, 6], [6, 4], [3, 1, 6], [1, 6, 4], [3, 1, 6, 4]`.

### Example 3
- **Input:** `arr[] = [1, 2, 3, 4], l = 5, r = 7`
- **Output:** `0`
- **Explanation:** There is no subarray where the maximum is at least 5 and at most 7.

## Constraints
- `1 ≤ arr.size() ≤ 5 * 10^4`
- `1 ≤ arr[i] ≤ 10^8`
- `1 ≤ l ≤ r`
- `r ≤ 10^8`

## Best Approach
Instead of checking the maximum of every subarray directly, we count the number of subarrays whose maximum element is **at most `limit`** using a helper function `count(arr, limit)`:
- Traverse the array while maintaining `len` (the length of the current contiguous segment of elements `<= limit`).
- Whenever `num <= limit`, increment `len` and add `len` to `total` (because `len` new valid subarrays end at the current element).
- Otherwise, reset `len = 0`.

Then, the number of subarrays whose maximum lies in `[l, r]` is simply:
