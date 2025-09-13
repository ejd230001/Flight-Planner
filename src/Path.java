import java.util.LinkedList;
import java.util.Stack;

public class Path {
    LinkedList<Vertex> pathList;

    // Constructor, places all vertices in the passed stack into a LinkedList of vertices
    public Path(Stack<Vertex> path) {
        pathList = new LinkedList<>();
        pathList.addAll(path);
    }

    // Returns the time it takes to traverse a path
    public int getPathTime() {
        int time = 0;
        for (int i = 0; i < pathList.size() - 1; i++) {
            time += pathList.get(i).getEdge(pathList.get(i + 1).getVertexName()).getTime();
        }
        return time;
    }

    // Returns the cost of a path
    public int getPathCost() {
        int cost = 0;
        for (int i = 0; i < pathList.size() - 1; i++) {
            cost += pathList.get(i).getEdge(pathList.get(i + 1).getVertexName()).getCost();
        }
        return cost;
    }

    // Helper method to assist Graph class with output of a path
    public String getOutput(int pathNum) {
        String output = "";
        for (int i = 0; i < pathList.size() - 1; i++) {
            output += pathList.get(i).getVertexName() + " -> ";
        }
        output += pathList.get(pathList.size() - 1).getVertexName() + ". Time: " + getPathTime() + " Cost: " + String.format("%.2f", (double) getPathCost()) + "\n";

        return output;
    }
}
