public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(false);

        graph.addEdge("Almaty", "Astana", 2.0);
        graph.addEdge("Almaty", "Shymkent", 4.0);
        graph.addEdge("Astana", "Kostanay", 7.0);
        graph.addEdge("Astana", "Pavlodar", 3.0);
        graph.addEdge("Shymkent", "Kyzylorda", 1.0);
        graph.addEdge("Kyzylorda", "Kostanay", 2.0);
        graph.addEdge("Pavlodar", "Kostanay", 1.0);

        Vertex<String> start = graph.getVertex("Almaty");
        Vertex<String> finish = graph.getVertex("Kostanay");

        System.out.println("BFS path:");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(start);
        bfs.printPathTo(finish);

        System.out.println();

        System.out.println("Dijkstra shortest path:");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(start);
        dijkstra.printPathTo(finish);
        dijkstra.printDistanceTo(finish);
    }
}