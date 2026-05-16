import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Search<V> {
    protected Vertex<V> start;
    protected Map<Vertex<V>, Vertex<V>> previous;

    public Search(Vertex<V> start) {
        this.start = start;
        this.previous = new HashMap<>();
    }

    public boolean hasPathTo(Vertex<V> destination) {
        return start.equals(destination) || previous.containsKey(destination);
    }

    public List<Vertex<V>> pathTo(Vertex<V> destination) {
        if (!hasPathTo(destination)) {
            return Collections.emptyList();
        }

        List<Vertex<V>> path = new ArrayList<>();
        Vertex<V> current = destination;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);
        return path;
    }

    public void printPathTo(Vertex<V> destination) {
        List<Vertex<V>> path = pathTo(destination);

        if (path.isEmpty()) {
            System.out.println("No path from " + start + " to " + destination);
            return;
        }

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}