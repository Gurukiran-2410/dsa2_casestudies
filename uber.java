// file: uber.java

class SegmentTree {

    double[] tree;
    double[] lazy;
    int n;

    SegmentTree(int n) {
        this.n = n;
        tree = new double[4 * n];
        lazy = new double[4 * n];
        build(1, 0, n - 1);
    }

    void build(int idx, int l, int r) {
        if (l == r) {
            tree[idx] = 1.0; // initial surge = 1.0
            return;
        }

        int mid = (l + r) / 2;
        build(2 * idx, l, mid);
        build(2 * idx + 1, mid + 1, r);

        tree[idx] = Math.max(tree[2 * idx], tree[2 * idx + 1]);
    }

    void push(int idx) {
        if (lazy[idx] != 0) {
            tree[idx] += lazy[idx];

            if (2 * idx < lazy.length) {
                lazy[2 * idx] += lazy[idx];
                lazy[2 * idx + 1] += lazy[idx];
            }

            lazy[idx] = 0;
        }
    }

    void update(int idx, int l, int r, int ql, int qr, double val) {

        push(idx);

        if (r < ql || l > qr) return;

        if (ql <= l && r <= qr) {
            lazy[idx] += val;
            push(idx);
            return;
        }

        int mid = (l + r) / 2;

        update(2 * idx, l, mid, ql, qr, val);
        update(2 * idx + 1, mid + 1, r, ql, qr, val);

        tree[idx] = Math.max(tree[2 * idx], tree[2 * idx + 1]);
    }

    double query(int idx, int l, int r, int ql, int qr) {

        push(idx);

        if (r < ql || l > qr) return Double.MIN_VALUE;

        if (ql <= l && r <= qr) return tree[idx];

        int mid = (l + r) / 2;

        double left = query(2 * idx, l, mid, ql, qr);
        double right = query(2 * idx + 1, mid + 1, r, ql, qr);

        return Math.max(left, right);
    }
}

public class uber {

    public static void main(String[] args) {

        int n = 16;
        SegmentTree st = new SegmentTree(n);

        // 1. update [3, 9] += 0.5
        st.update(1, 0, n - 1, 3, 9, 0.5);

        // 2. update [7, 14] += 0.3
        st.update(1, 0, n - 1, 7, 14, 0.3);

        // 3. query max [0, 15]
        System.out.println("Max [0,15]: " +
                st.query(1, 0, n - 1, 0, 15));

        // 4. update [2, 6] += 0.7
        st.update(1, 0, n - 1, 2, 6, 0.7);

        // 5. query max [4, 10]
        System.out.println("Max [4,10]: " +
                st.query(1, 0, n - 1, 4, 10));
    }
}
