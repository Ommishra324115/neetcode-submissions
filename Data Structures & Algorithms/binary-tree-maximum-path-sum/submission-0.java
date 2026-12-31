class Solution {
    int max = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        sum(root);
        return max;
    }

    public int sum(TreeNode root) {
        if (root == null) return 0;
        int leftSum = sum(root.left);
        int rightSum = sum(root.right);
        int currentSum = root.val
                       + Math.max(0, leftSum)
                       + Math.max(0, rightSum);
        max = Math.max(max, currentSum);
        return root.val + Math.max(0, Math.max(leftSum, rightSum));
    }
}