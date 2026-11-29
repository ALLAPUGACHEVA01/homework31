import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Graph {
    final List<Vertex> vertices = new ArrayList<>();
    private final boolean directed;

    public Graph(boolean directed) { this.directed = directed; }

    public Vertex addVertex(String name) {
        for (Vertex vertex : vertices) {
            if (vertex.name.equals(name)) throw new IllegalArgumentException("Вершина уже есть");
        }
        Vertex vertex = new Vertex(name, vertices.size());
        vertices.add(vertex);
        return vertex;
    }

    public Vertex get(String name) {
        for (Vertex vertex : vertices) if (vertex.name.equals(name)) return vertex;
        throw new IllegalArgumentException("Нет вершины " + name);
    }

    public void addEdge(String first, String second, int weight) {
        Vertex a = get(first), b = get(second);
        a.edges.add(new Edge(b, weight));
        a.edges.sort(Comparator.comparing(edge -> edge.target.name));
        if (!directed) {
            b.edges.add(new Edge(a, weight));
            b.edges.sort(Comparator.comparing(edge -> edge.target.name));
        }
    }

    public Result solve(String start) {
        for (Vertex vertex : vertices) {
            for (Edge edge : vertex.edges) {
                if (edge.weight < 0) throw new IllegalArgumentException("Дейкстра не допускает отрицательные веса");
            }
        }
        Result result = new Result(vertices.size(), get(start).index);
        result.distance[result.start] = 0;
        boolean[] visited = new boolean[vertices.size()];
        for (int step = 0; step < vertices.size(); step++) {
            int best = -1;
            for (int i = 0; i < vertices.size(); i++) {
                if (visited[i] || result.distance[i] == Long.MAX_VALUE) continue;
                if (best == -1 || result.distance[i] < result.distance[best]
                        || result.distance[i] == result.distance[best]
                        && vertices.get(i).name.compareTo(vertices.get(best).name) < 0) best = i;
            }
            if (best == -1) break;
            visited[best] = true;
            Vertex current = vertices.get(best);
            result.order.add(current.name);
            for (Edge edge : current.edges) {
                int next = edge.target.index;
                long distance = result.distance[best] + edge.weight;
                if (distance < result.distance[next]) {
                    result.distance[next] = distance;
                    result.previous[next] = best;
                }
            }
        }
        return result;
    }

    public static Graph example() {
        Graph graph = new Graph(false);
        for (String name : new String[]{"A", "B", "C", "D", "E", "F"}) graph.addVertex(name);
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("B", "D", 1);
        graph.addEdge("B", "E", 1);
        graph.addEdge("C", "E", 1);
        graph.addEdge("D", "E", 1);
        graph.addEdge("E", "F", 1);
        return graph;
    }
}
