class Node {
    int score;
    int height;
    int size;
    Node left, right;

    Node(int score) {
        this.score = score;
        this.height = 1;
        this.size = 1;
    }
}

class QuizClash {

    Node root;

    int height(Node n) { return (n == null) ? 0 : n.height; }
    int size(Node n) { return (n == null) ? 0 : n.size; }

    void update(Node n) {
        if (n == null) return;
        n.height = 1 + Math.max(height(n.left), height(n.right));
        n.size = 1 + size(n.left) + size(n.right);
    }

    int balance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node t = x.right;

        x.right = y;
        y.left = t;

        update(y);
        update(x);

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node t = y.left;

        y.left = x;
        x.right = t;

        update(x);
        update(y);

        return y;
    }

    Node insert(Node node, int score) {
        if (node == null) return new Node(score);

        if (score < node.score)
            node.left = insert(node.left, score);
        else
            node.right = insert(node.right, score);

        update(node);

        int b = balance(node);

        if (b > 1 && score < node.left.score) return rightRotate(node);
        if (b < -1 && score >= node.right.score) return leftRotate(node);

        if (b > 1) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (b < -1) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    Node delete(Node node, int score) {
        if (node == null) return null;

        if (score < node.score)
            node.left = delete(node.left, score);
        else if (score > node.score)
            node.right = delete(node.right, score);
        else {
            if (node.left == null || node.right == null)
                node = (node.left != null) ? node.left : node.right;
            else {
                Node min = node.right;
                while (min.left != null) min = min.left;

                node.score = min.score;
                node.right = delete(node.right, min.score);
            }
        }

        if (node == null) return null;

        update(node);

        int b = balance(node);

        if (b > 1 && balance(node.left) >= 0) return rightRotate(node);
        if (b > 1) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (b < -1 && balance(node.right) <= 0) return leftRotate(node);
        if (b < -1) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    int getRank(Node node, int score) {
        if (node == null) return 0;

        if (score < node.score)
            return size(node.right) + 1 + getRank(node.left, score);
        else if (score > node.score)
            return getRank(node.right, score);
        else
            return size(node.right) + 1;
    }

    void topK(Node node, int k, int[] c) {
        if (node == null || c[0] >= k) return;

        topK(node.right, k, c);

        if (c[0] < k) {
            System.out.println(node.score);
            c[0]++;
        }

        topK(node.left, k, c);
    }

    void add(int score) { root = insert(root, score); }
    void remove(int score) { root = delete(root, score); }
    int rankOf(int score) { return getRank(root, score); }

    void printTopK(int k) {
        topK(root, k, new int[]{0});
    }
}

// ---------------- MAIN ----------------
public class Main1 {
    public static void main(String[] args) {

        QuizClash qc = new QuizClash();

        qc.add(50);
        qc.add(20);
        qc.add(70);
        qc.add(10);
        qc.add(90);
        qc.add(60);

        System.out.println("Top 3:");
        qc.printTopK(3);

        System.out.println("\nRank of 50: " + qc.rankOf(50));
        System.out.println("Rank of 90: " + qc.rankOf(90));

        qc.remove(70);

        System.out.println("\nAfter delete:");
        qc.printTopK(3);
    }
}