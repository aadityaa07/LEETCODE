import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        backtrack(0, candidates, target, new ArrayList<>(), ans);

        return ans;
    }

    public void backtrack(int index, int[] candidates, int target,
                          List<Integer> list, List<List<Integer>> ans) {

        // Target achieved
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        // No candidates left
        if (index == candidates.length) {
            return;
        }

        // Choose the current element
        if (candidates[index] <= target) {

            list.add(candidates[index]);

            // Same index because repetition is allowed
            backtrack(index, candidates, target - candidates[index],
                      list, ans);

            // Undo the choice
            list.remove(list.size() - 1);
        }

        // Skip the current element
        backtrack(index + 1, candidates, target, list, ans);
    }
}