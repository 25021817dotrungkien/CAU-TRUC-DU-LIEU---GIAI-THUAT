import java.util.*;

class Node {
    Node left;
    Node right;
    int data;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

class Solution {

    /*
    class Node
        int data;
        Node left;
        Node right;
    */
    public static boolean contains(Node root, int v) {
        if (root == null) {
            return false;
        }
        if (root.data == v) {
            return true;
        }
        if (v < root.data) {
            return contains(root.left, v);
        }
        return contains(root.right, v);
    }
    public static Node lca(Node root, int v1, int v2) {
        if (root.data == v1 || root.data == v2) {
            return root;
        }
        int min_v = Math.min(v1, v2), max_v = Math.max(v1, v2);
        boolean ok_l = contains(root.left, min_v), ok_r = contains(root.right, max_v);
        if (ok_l && ok_r) {
            return root;
        }
        if (ok_l) {
            return lca(root.left, v1, v2);
        }
        return lca(root.right, v1, v2);
    }