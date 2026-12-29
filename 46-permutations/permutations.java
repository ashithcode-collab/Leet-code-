
import java.util.*;

class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, temp, used, result);

        return result;
    }

    private void backtrack(int[] nums,
                           List<Integer> temp,
                           boolean[] used,
                           List<List<Integer>> result) {

        // Base condition
        if (temp.size() == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            // Choose
            temp.add(nums[i]);
            used[i] = true;

            // Explore
            backtrack(nums, temp, used, result);

            // Undo (Backtrack)
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}
