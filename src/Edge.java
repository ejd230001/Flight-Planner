import java.util.LinkedList;

public class Edge {
    LinkedList<Object> edge;

    // Constructor, initializes linked list of edge data
    public Edge(String name, int cost, int time) {
        edge = new LinkedList<>();
        edge.add(name);
        edge.add(cost);
        edge.add(time);
    }

    // Returns the terminal vertex of an edge
    public String getDestination() {
        return (String) edge.get(0);
    }

    // Returns the cost of an edge
    public int getCost() {
        return (int) edge.get(1);
    }

    // Returns the time of an edge
    public int getTime() {
        return (int) edge.get(2);
    }
}
