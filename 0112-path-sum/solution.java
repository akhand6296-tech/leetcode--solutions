/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    public boolean hasPathSum(TreeNode root, int targetSum) {

        // Base case: Empty tree
        if (root == null) {
            return false;
        }

        // Subtract current node's value
        targetSum -= root.val;

        // Check if we reached a leaf node
        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        // Check left and right subtrees
        boolean left = hasPathSum(root.left, targetSum);
        boolean right = hasPathSum(root.right, targetSum);

        return left || right;
    }
}
