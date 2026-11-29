import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Result {
    final long[] distance;
    final int[] previous;
    final int start;
    final List<String> order = new ArrayList<>();

    Result(int size, int start) {
        this.start = start;
        distance = new long[size];
        previous = new int[size];
        Arrays.fill(distance, Long.MAX_VALUE);
        Arrays.fill(previous, -1);
    }

    public List<String> path(Graph graph, String finish) {
        int index = graph.get(finish).index;
        List<String> path = new ArrayList<>();
        if (distance[index] == Long.MAX_VALUE) return path;
        while (index != -1) {
            path.add(graph.vertices.get(index).name);
            index = previous[index];
        }
        Collections.reverse(path);
        return path;
    }
}
