import java.util.LinkedList;

public class Vertex {
    private String vertexName;
    private LinkedList<Edge> edges;

    // Constructor, initializes ArrayList of edges
    public Vertex(String name, String terminal, int cost, int time) {
        vertexName = name;
        edges = new LinkedList<>();
        edges.add(new Edge(terminal, cost, time));
    }

    // Returns name of vertex
    public String getVertexName() {
        return vertexName;
    }

    // Adds a specified edge to the vertex
    public void addEdge(String terminal, int cost, int time) {
        edges.add(new Edge(terminal, cost, time));
    }

    // Returns the number of edges associated with the vertex
    public int getNumEdges() {
        return edges.size();
    }

    // Returns an edge based on index
    public Edge getEdge(int index) {
        return edges.get(index);
    }

    // Returns an edge based on name
    public Edge getEdge(String name) {
        for (Edge edge : edges)
            if (edge.getDestination().equals(name))
                return edge;
        return edges.get(0);
    }
}
