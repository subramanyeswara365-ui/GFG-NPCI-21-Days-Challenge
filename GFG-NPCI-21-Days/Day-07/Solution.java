import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();

        for (int current : arr) {
            // Binary Search to find the first element strictly greater than current (upper_bound)
            int left = 0, right = tails.size();
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails.get(mid) <= current) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            if (left == tails.size()) {
                tails.add(current);
            } else {
                tails.set(left, current);
            }
        }

        return tails.size();
    }
}
