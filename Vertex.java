import java.util.ArrayList;
import java.util.List;

public class Vertex {
    final String name;
    final int index;
    final List<Edge> edges = new ArrayList<>();

    Vertex(String name, int index) {
        this.name = name;
        this.index = index;
    }
}
