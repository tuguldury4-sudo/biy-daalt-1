import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

// 5. Construct Binary Tree from Preorder and Inorder Traversal
// O(n) time, O(n) for the index map, and O(h) stack space for tree height h.
class Task5 {
    static class TreeNode {
        final int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inorderIndices = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderIndices.put(inorder[i], i);
        }
        return build(preorder, 0, 0, inorder.length - 1, inorderIndices);
    }

    private static TreeNode build(int[] preorder, int preStart, int inStart,
                                  int inEnd, Map<Integer, Integer> inorderIndices) {
        if (inStart > inEnd) return null;

        int value = preorder[preStart];
        int mid = inorderIndices.get(value);
        int leftSize = mid - inStart;
        TreeNode root = new TreeNode(value);
        root.left = build(preorder, preStart + 1, inStart, mid - 1, inorderIndices);
        root.right = build(preorder, preStart + 1 + leftSize, mid + 1, inEnd, inorderIndices);
        return root;
    }

    private static List<Integer> levelOrder(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.remove();
            if (node == null) {
                values.add(null);
            } else {
                values.add(node.val);
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        while (!values.isEmpty() && values.get(values.size() - 1) == null) {
            values.remove(values.size() - 1);
        }
        return values;
    }

    public static void main(String[] args) {
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        System.out.println(levelOrder(buildTree(preorder, inorder)));
        System.out.println(levelOrder(buildTree(new int[]{-1}, new int[]{-1})));
    }
}
