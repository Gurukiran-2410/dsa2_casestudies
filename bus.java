// bus.java

import java.util.*;

class Edge {
    int source, destination, weight;

    Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }
}

public class bus {

    static void bellmanFord(List<Edge> edges, int vertices, int source) {

        int[] distance = new int[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[source] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i < vertices; i++) {
            for (Edge e : edges) {

                if (distance[e.source] != Integer.MAX_VALUE &&
                    distance[e.source] + e.weight < distance[e.destination]) {

                    distance[e.destination] =
                            distance[e.source] + e.weight;
                }
            }
        }

        // Check for negative cycle
        boolean negativeCycle = false;

        for (Edge e : edges) {
            if (distance[e.source] != Integer.MAX_VALUE &&
                distance[e.source] + e.weight < distance[e.destination]) {

                negativeCycle = true;
                break;
            }
        }

        if (negativeCycle) {
            System.out.println("Negative Weight Cycle Detected");
            return;
        }

        String[] hubs = {
                "MJC", "KEM", "JAY",
                "KOR", "WHF", "HBR", "MRT"
        };

        System.out.println("Shortest Travel Time from MJC:");

        for (int i = 0; i < vertices; i++) {
            System.out.println(
                    "MJC -> " + hubs[i] + " = " +
                    distance[i] + " min"
            );
        }
    }

    public static void main(String[] args) {

        int vertices = 7;

        List<Edge> edges = new ArrayList<>();

        // MJC=0, KEM=1, JAY=2, KOR=3, WHF=4, HBR=5, MRT=6

        edges.add(new Edge(0, 1, 8));   // MJC -> KEM
        edges.add(new Edge(0, 2, 5));   // MJC -> JAY
        edges.add(new Edge(0, 3, 12));  // MJC -> KOR

        edges.add(new Edge(2, 3, 4));   // JAY -> KOR

        edges.add(new Edge(1, 5, 7));   // KEM -> HBR
        edges.add(new Edge(1, 4, 10));  // KEM -> WHF

        edges.add(new Edge(3, 4, 6));   // KOR -> WHF
        edges.add(new Edge(3, 6, 9));   // KOR -> MRT

        edges.add(new Edge(4, 5, 5));   // WHF -> HBR
        edges.add(new Edge(5, 6, 11));  // HBR -> MRT

        edges.add(new Edge(4, 6, -3));  // WHF -> MRT (negative edge)

        bellmanFord(edges, vertices, 0);
    }
}