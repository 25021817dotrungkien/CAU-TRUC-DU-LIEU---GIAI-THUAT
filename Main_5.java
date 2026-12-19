import java.util.Scanner;
import java.util.TreeSet;

public class find_the_running_median {
    static class Node implements Comparable<Node> {
        int val;
        int id;
        Node(int val, int id) {
            this.val = val;
            this.id = id;
        }
        public int compareTo(Node other) {
            if (this.val != other.val) {
                return Integer.compare(this.val, other.val);
            }
            return Integer.compare(this.id, other.id);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TreeSet<Node> L = new TreeSet<>();
        TreeSet<Node> R = new TreeSet<>();

        for (int i = 1; i <= n; ++i) {
            int v = sc.nextInt();
            Node node = new Node(v, i);
            if (L.isEmpty() || v <= L.last().val) {
                L.add(node);
            } else {
                R.add(node);
            }
            if (L.size() > R.size() + 1) {
                R.add(L.pollLast());
            } else if (L.size() < R.size()) {
                L.add(R.pollFirst());
            }
            if ((i & 1) == 1) {
                System.out.println((double) L.last().val);
            } else {
                System.out.println(((double) L.last().val + (double) R.first().val) / 2.0);
            }
        }
        sc.close();
    }
}