# Day 06 – Initial Arrangement of Cards

📅 **Date:** 31 December 2026  
🏷️ **Platform:** GeeksforGeeks × NPCI  
📊 **Difficulty:** Medium  
⭐ **Points:** 4  
💻 **Language:** Java

---

## 1. Problem Understanding

Given `n` cards numbered from `1` to `n`, find an initial arrangement of these cards such that the following process removes them in the order `1, 2, 3, ..., n`.

For every number `k` from `1` to `n`:

1. Move the first `k` cards one by one from the front to the back of the deck.
2. Remove the card currently at the front.
3. The removed card must be equal to `k`.
4. If the removed card is not equal to `k`, the arrangement is invalid.

Return the initial arrangement of the cards.

**Note:** Exactly one valid arrangement exists for every `n`.

## 2. Examples

**Example 1:**

Input:
```text
n = 4
```

Output:
```text
[2, 1, 4, 3]
```

Explanation:

Initially, the deck is `[2, 1, 4, 3]`.

- Step 1: Move the first card to the end. Deck: `[1, 4, 3, 2]`. Remove `1`.
- Step 2: Move the first two cards to the end. Deck: `[2, 4, 3]`. Remove `2`.
- Step 3: Move the first three cards to the end. Deck: `[3, 4]`. Remove `3`.
- Step 4: Remove `4`.

Therefore, the initial arrangement is `[2, 1, 4, 3]`.

**Example 2:**

Input:
```text
n = 3
```

Output:
```text
[3, 1, 2]
```

Explanation:

The cards are removed in the required order: `1, 2, 3`.

## 3. Brute Force Approach – ArrayList Simulation

Maintain a list of all available positions.

For every card number `k`:

1. Calculate the required position using the current position and remaining card count.
2. Find the corresponding available position in the list.
3. Place `k` at that position in the answer array.
4. Remove that position from the available list.
5. Continue until all positions are filled.

Since removing an element from an ArrayList requires shifting subsequent elements, this approach takes quadratic time.

**Complexity:**
- Time Complexity: O(n²)
- Auxiliary Space: O(n)

## 4. Optimal Approach – Fenwick Tree (Binary Indexed Tree)

**Key Concept:** Fenwick Tree + Order Statistics.

Instead of searching and removing available positions using an ArrayList, use a Fenwick Tree to efficiently find the kth available position.

Initially, all positions are available, so each position has a value of `1`.

**Steps:**

1. Initialize a Fenwick Tree with all positions available.
2. Maintain the number of remaining positions.
3. For every `k` from `1` to `n`, calculate:

   `pos = (pos + k) % remaining`

4. Use the `findKth()` operation to locate the `(pos + 1)`th available position.
5. Place `k` at that position in the answer array.
6. Update the Fenwick Tree by subtracting `1` from that position.
7. Decrease the remaining position count.
8. Convert the answer array into an ArrayList and return it.

**Important Fenwick Tree Operations:**

- `add()`: Updates the availability of a position.
- `findKth()`: Finds the position of the kth available element.
- `highestOneBit()`: Helps perform efficient binary lifting to find the required position.

## 5. Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time Complexity | O(n log n) | n order-statistic queries and updates |
| Auxiliary Space | O(n) | Fenwick Tree and answer array |

The Fenwick Tree makes finding and removing available positions much faster than using an ArrayList.

## 6. Java Solution

See `Solution.java` in this folder.

## 7. Learning Resources

### Theory
- GeeksforGeeks – Fenwick Tree: https://www.geeksforgeeks.org/binary-indexed-tree-or-fenwick-tree-2/
- GeeksforGeeks – Binary Indexed Tree: https://www.geeksforgeeks.org/dsa/binary-indexed-tree-or-fenwick-tree/
- GeeksforGeeks – Binary Lifting: https://www.geeksforgeeks.org/dsa/binary-lifting-guide-for-competitive-programming/

### Video Learning
- YouTube – Fenwick Tree Explained: https://www.youtube.com/results?search_query=Fenwick+Tree+Binary+Indexed+Tree+Java
- YouTube – Fenwick Tree Find Kth Element: https://www.youtube.com/results?search_query=Fenwick+Tree+Find+Kth+Smallest+Element
- YouTube – Initial Arrangement of Cards GFG: https://www.youtube.com/results?search_query=Initial+Arrangement+of+Cards+GeeksforGeeks

## 8. Submission Result

- Status: Solved ✅
- Difficulty: Medium
- Accuracy: 52.56%
- Points: 4

---

**Day 06 Completed! 🚀**

Keep solving. Keep learning. Stay consistent!
