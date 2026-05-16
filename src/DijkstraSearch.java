import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distances;

    public DijkstraSearch(Vertex<V> start) {
        super(start);
        this.distances = new HashMap<>();
        dijkstra();
    }

    private void dijkstra() {
        PriorityQueue<Vertex<V>> queue = new PriorityQueue<>(
                Comparator.comparingDouble(this::getDistance)
        );

        distances.put(start, 0.0);
        queue.add(start);

        while (!queue.isEmpty()) {
            Vertex<V> current = queue.poll();

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDistance = getDistance(current) + weight;

                if (newDistance < getDistance(neighbor)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, current);

                    queue.remove(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    public double getDistance(Vertex<V> vertex) {
        return distances.getOrDefault(vertex, Double.MAX_VALUE);
    }

    public void printDistanceTo(Vertex<V> destination) {
        if (!hasPathTo(destination)) {
            System.out.println("No path from " + start + " to " + destination);
            return;
        }

        System.out.println("Distance from " + start + " to " + destination + ": "
                + getDistance(destination));
    }
}