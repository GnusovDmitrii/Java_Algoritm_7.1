import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Graph<T> {
    private List<Vertex<T>> vertices = new ArrayList<>();

    public Vertex<T> createVertex(T value) {
        Vertex<T> v = new Vertex<>(value);
        vertices.add(v);
        return v;
    }

    public void createEdge(Vertex<T> a, Vertex<T> b) {
        a.getAdjacent().add(b);
        b.getAdjacent().add(a);
    }

    public boolean isConnected(Vertex<T> a, Vertex<T> b) {
        return dfsFind(a, b, new HashSet<>());
    }

    private boolean dfsFind(Vertex<T> v, Vertex<T> target, Set<Vertex<T>> visited) {

        if (v.equals(target)) {
            return true;
        }


        visited.add(v);


        for (Vertex<T> neighbor : v.getAdjacent()) {
            if (!visited.contains(neighbor)) {
                if (dfsFind(neighbor, target, visited)) {
                    return true;
                }
            }
        }

        return false; // Путь не найден
    }
}
