import java.util.*;

class Solution {

    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);

        boolean[] visited = new boolean[nums.length];

        backtrack(nums, visited, new ArrayList<>(), ans);

        return ans;
    }

    public void backtrack(int[] nums,
                          boolean[] visited,
                          List<Integer> current,
                          List<List<Integer>> ans) {

        if (current.size() == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (visited[i]) {
                continue;
            }

            if (i > 0 &&
                nums[i] == nums[i - 1] &&
                !visited[i - 1]) {
                continue;
            }

            current.add(nums[i]);
            visited[i] = true;

            backtrack(nums, visited, current, ans);

            visited[i] = false;
            current.remove(current.size() - 1);
        }
    }
}

