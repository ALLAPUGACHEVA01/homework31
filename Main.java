public class Main {
    public static void main(String[] args) {
        Graph graph = Graph.example();
        Result result = graph.solve("A");
        System.out.println("Вариант 8 C22. Дейкстра");
        System.out.println("Порядок: " + String.join(" ", result.order));
        for (Vertex vertex : graph.vertices) {
            long distance = result.distance[vertex.index];
            System.out.println(vertex.name + ": " + (distance == Long.MAX_VALUE ? "INF" : distance));
        }
        var path = result.path(graph, "F");
        System.out.println(path.isEmpty() ? "Путь A-F отсутствует" : "Путь: " + String.join(" -> ", path));
        if (!path.isEmpty()) System.out.println("Вес пути: " + result.distance[graph.get("F").index]);
    }
}
