class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }

    private void backtrack(int[] arr, int target, int index,
                           List<Integer> current,
                           List<List<Integer>> ans) {

        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        if (index == arr.length || target < 0) {
            return;
        }

        // take
        current.add(arr[index]);
        backtrack(arr, target - arr[index], index, current, ans);
        current.remove(current.size() - 1);

        // don't take
        backtrack(arr, target, index + 1, current, ans);
    }
}
