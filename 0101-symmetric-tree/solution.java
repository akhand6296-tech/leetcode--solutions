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

    public boolean isSymmetric(TreeNode root) {

        if (root == null) {
            return true;
        }

        // Create an inverted copy of left subtree
        TreeNode inverted = invertCopy(root.left);

        // Compare inverted left subtree with right subtree
        return isSameTree(inverted, root.right);
    }

    // Create inverted copy without modifying original tree
    private TreeNode invertCopy(TreeNode root) {

        if (root == null) {
            return null;
        }

        TreeNode node = new TreeNode(root.val);

        // Swap left and right recursively
        node.left = invertCopy(root.right);
        node.right = invertCopy(root.left);

        return node;
    }

    // Compare two trees
    private boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        boolean left = isSameTree(p.left, q.left);
        boolean right = isSameTree(p.right, q.right);

        return left && right;
    }
}
