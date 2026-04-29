package week12ds;

public class Soal4_3e {

    static void printLeaves(TreeNode node) {
        if (node == null) return;

        if (node.isLeaf()) {
            System.out.print(node.data + " ");
            return; 
        }

        for (TreeNode child : node.children) {
            printLeaves(child);
        }
    }

    public static void main(String[] args) {
        TreeNode root = TreeNode.buildFigure1();

        System.out.print("Leaf nodes (kiri ke kanan): ");
        printLeaves(root);
        System.out.println();
        // Expected: G F I J K L N
    }
}