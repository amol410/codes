import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val; this.left = left; this.right = right;
    }
}

public class Main {
    public static long maxPathSum(TreeNode root) {
        if (root == null) return 0;
        long best = Long.MIN_VALUE;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Long> sums = new ArrayDeque<>();
        nodes.push(root);
        sums.push((long) root.val);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            long curr = sums.pop();
            if (node.left == null && node.right == null) {
                best = Math.max(best, curr);
            }
            if (node.left != null) {
                nodes.push(node.left);
                sums.push(curr + node.left.val);
            }
            if (node.right != null) {
                nodes.push(node.right);
                sums.push(curr + node.right.val);
            }
        }
        return best;
    }

    // test cases
    static int passed = 0, failed = 0;

    static void check(String name, long actual, long expected) {
        if (actual == expected) {
            passed++;
            System.out.println("PASS " + name + ": " + actual);
        } else {
            failed++;
            System.out.println("FAIL " + name + ": got " + actual + ", expected " + expected);
        }
    }

    public static void main(String[] args) {
        TreeNode sample = new TreeNode(10,
            new TreeNode(20, new TreeNode(15), new TreeNode(25)),
            new TreeNode(5, null, new TreeNode(30)));
        check("sample tree", maxPathSum(sample), 55);

        check("empty tree", maxPathSum(null), 0);

        check("single node", maxPathSum(new TreeNode(7)), 7);

        check("single negative node", maxPathSum(new TreeNode(-3)), -3);

        TreeNode allNegative = new TreeNode(-10,
            new TreeNode(-2), new TreeNode(-5, new TreeNode(-1), null));
        check("all negative values", maxPathSum(allNegative), -12);

        TreeNode leftSkewed = new TreeNode(1,
            new TreeNode(2, new TreeNode(3, new TreeNode(4), null), null), null);
        check("left skewed", maxPathSum(leftSkewed), 10);

        TreeNode internalNotLeaf = new TreeNode(5,
            new TreeNode(100, null, new TreeNode(-200)), new TreeNode(1));
        check("internal node is not a leaf", maxPathSum(internalNotLeaf), 6);

        TreeNode large = new TreeNode(Integer.MAX_VALUE,
            new TreeNode(Integer.MAX_VALUE), null);
        check("no int overflow", maxPathSum(large), 2L * Integer.MAX_VALUE);

        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}
