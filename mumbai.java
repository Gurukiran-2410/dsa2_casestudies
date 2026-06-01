// file: mumbai.java

import java.util.*;

class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

class DSU {
    int parent[];

    DSU(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}

public class mumbai {

    public static void main(String[] args) {

        int n = 8; // M + A,B,C,D,E,F,G = 8 nodes

        List<Edge> edges = new ArrayList<>();

        // edges from diagram (hardcoded)
        edges.add(new Edge(0, 1, 2)); // A-B
        edges.add(new Edge(1, 2, 2)); // B-C
        edges.add(new Edge(1, 3, 3)); // B-M
        edges.add(new Edge(0, 3, 4)); // A-M
        edges.add(new Edge(2, 3, 5)); // C-M
        edges.add(new Edge(2, 6, 3)); // C-G
        edges.add(new Edge(3, 6, 6)); // M-G
        edges.add(new Edge(3, 4, 4)); // M-E
        edges.add(new Edge(4, 5, 2)); // E-F
        edges.add(new Edge(5, 6, 4)); // F-G
        edges.add(new Edge(0, 4, 7)); // A-D
        edges.add(new Edge(3, 7, 4)); // M-D (extra node index example)

        // sort by weight (Kruskal)
        edges.sort((a, b) -> a.w - b.w);

        DSU dsu = new DSU(n);

        int mstCost = 0;

        System.out.println("MST Edges:");

        for (Edge e : edges) {
            if (dsu.find(e.u) != dsu.find(e.v)) {
                dsu.union(e.u, e.v);
                mstCost += e.w;
                System.out.println(e.u + " - " + e.v + " : " + e.w);
            }
        }

        System.out.println("\nMST Total Cost: " + mstCost);
    }
}