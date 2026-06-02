import java.util.*;

// Edge Class
class Edge {

    int source;
    int destination;
    int weight;

    Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }
}

// Graph Class
class Graph {

    int vertices;
    int edges;
    Edge[] edge;

    Graph(int vertices, int edges) {

        this.vertices = vertices;
        this.edges = edges;

        edge = new Edge[edges];

        for (int i = 0; i < edges; i++) {
            edge[i] = new Edge(0, 0, 0);
        }
    }

    // Bellman-Ford Algorithm
    void bellmanFord(int source) {

        int[] distance = new int[vertices];

        // Initialize distances
        for (int i = 0; i < vertices; i++) {
            distance[i] = Integer.MAX_VALUE;
        }

        distance[source] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i < vertices; i++) {

            for (int j = 0; j < edges; j++) {

                int u = edge[j].source;
                int v = edge[j].destination;
                int w = edge[j].weight;

                if (distance[u] != Integer.MAX_VALUE &&
                    distance[u] + w < distance[v]) {

                    distance[v] = distance[u] + w;
                }
            }
        }

        // Check Negative Cycle
        boolean negativeCycle = false;

        for (int j = 0; j < edges; j++) {

            int u = edge[j].source;
            int v = edge[j].destination;
            int w = edge[j].weight;

            if (distance[u] != Integer.MAX_VALUE &&
                distance[u] + w < distance[v]) {

                negativeCycle = true;
                break;
            }
        }

        // Display Results
        System.out.println("\nShortest Distance from Main Election Server:");

        for (int i = 0; i < vertices; i++) {
            System.out.println("Node " + i + " -> " + distance[i]);
        }

        System.out.println("\nFraud Detection:");

        if (negativeCycle) {
            System.out.println("Suspicious Network Activity Detected!");
        } else {
            System.out.println("No Fraudulent Activity Detected.");
        }
    }
}

// Main Class
public class SecureVoteBellmanFord {

    public static void main(String[] args) {

        /*
            Election Network

            0 = Main Election Server
            1 = Polling Station A
            2 = Polling Station B
            3 = Regional Center
            4 = Vote Counting Center
        */

        int vertices = 5;
        int edges = 8;

        Graph graph = new Graph(vertices, edges);

        // Add Edges
        graph.edge[0] = new Edge(0, 1, 4);
        graph.edge[1] = new Edge(0, 2, 2);
        graph.edge[2] = new Edge(1, 2, 3);
        graph.edge[3] = new Edge(1, 3, 2);
        graph.edge[4] = new Edge(1, 4, 3);
        graph.edge[5] = new Edge(2, 1, 1);
        graph.edge[6] = new Edge(2, 3, 4);
        graph.edge[7] = new Edge(3, 4, 2);

        System.out.println("SecureVote - Digital Voting & Election Analytics System");
        System.out.println("------------------------------------------------------");

        System.out.println("\nElection Network Connections:");
        System.out.println("0 -> 1 (Weight 4)");
        System.out.println("0 -> 2 (Weight 2)");
        System.out.println("1 -> 2 (Weight 3)");
        System.out.println("1 -> 3 (Weight 2)");
        System.out.println("1 -> 4 (Weight 3)");
        System.out.println("2 -> 1 (Weight 1)");
        System.out.println("2 -> 3 (Weight 4)");
        System.out.println("3 -> 4 (Weight 2)");

        // Run Bellman-Ford
        graph.bellmanFord(0);
    }
}
