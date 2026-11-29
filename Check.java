import java.util.Arrays;

public class Check {
    static int count;

    static void check(String name, boolean ok, String actual) {
        System.out.println(name + ": " + actual + "; " + (ok ? "OK" : "FAIL"));
        if (!ok) throw new AssertionError(name);
        count++;
    }

    static Graph small(String... names) {
        Graph graph = new Graph(false);
        for (String name : names) graph.addVertex(name);
        return graph;
    }

    public static void main(String[] args) {
        Graph graph = Graph.example();
        Result result = graph.solve("A");
        String path = String.join(" ", result.path(graph, "F"));
        check("Основной граф, ожидается A B E F", path.equals("A B E F")
                && Arrays.equals(result.distance, new long[]{0, 1, 2, 2, 2, 3}), path + " / " + Arrays.toString(result.distance));
        Result again = graph.solve("A");
        check("Повторный запуск", Arrays.equals(result.distance, again.distance)
                && result.path(graph,"F").equals(again.path(graph,"F")), String.join(" ", again.path(graph,"F")));
        Graph one = small("A");
        Result single = one.solve("A");
        check("Одна вершина, ожидается A/0", single.distance[0] == 0
                && String.join(" ",single.path(one,"A")).equals("A"), single.path(one,"A").toString());
        Graph disconnected = small("A","F");
        Result none = disconnected.solve("A");
        check("Недостижимая F, ожидается INF/пусто", none.distance[1] == Long.MAX_VALUE
                && none.path(disconnected,"F").isEmpty(), none.path(disconnected,"F").toString());
        Graph cycle = small("A","B","F");
        cycle.addEdge("A","B",1);
        cycle.addEdge("B","F",1);
        cycle.addEdge("F","A",1);
        Result ring = cycle.solve("A");
        check("Цикл, обход завершается", ring.order.size() == 3, ring.order.toString());
        Graph chain = small("A","B","F");
        chain.addEdge("A","B",1);
        chain.addEdge("B","F",1);
        Result line = chain.solve("A");
        check("Без цикла, ожидается A B F/2", line.distance[2] == 2
                && String.join(" ",line.path(chain,"F")).equals("A B F"), line.path(chain,"F").toString());
        Graph weighted = small("A","B","C","F");
        weighted.addEdge("A","B",5); weighted.addEdge("A","C",1);
        weighted.addEdge("C","B",1); weighted.addEdge("B","F",2); weighted.addEdge("C","F",10);
        Result shortest = weighted.solve("A");
        check("Разные веса, ожидается A C B F/4", shortest.distance[3] == 4
                && String.join(" ",shortest.path(weighted,"F")).equals("A C B F"), shortest.path(weighted,"F").toString());
        Graph zero = small("A","F"); zero.addEdge("A","F",0);
        check("Нулевой вес, ожидается 0", zero.solve("A").distance[1] == 0,"0");
        boolean rejected = false;
        Graph negative = small("A","F"); negative.addEdge("A","F",-1);
        try { negative.solve("A"); } catch (IllegalArgumentException e) { rejected = true; }
        check("Отрицательный вес отклонён", rejected, String.valueOf(rejected));
        System.out.println("Всего проверок: " + count);
    }
}
