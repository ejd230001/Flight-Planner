import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class PathCalculator {

    // Initializes various objects to prepare exhaustive search of all flight paths between two cities
    public static LinkedList<Path> calculatePaths(String start, String terminal) {
        Vertex startingNode = Graph.findVertex(start);
        ArrayList<String> notVisited = new ArrayList<>();
        Stack<Vertex> currentPath = new Stack<>();

        for (Vertex vertex : Graph.graph)
            notVisited.add(vertex.getVertexName());

        currentPath.push(startingNode);

        LinkedList<Path> paths = new LinkedList<>();
        searchPaths(startingNode, terminal, notVisited, currentPath, paths);

        return paths;
    }

    // Recursively calls itself to conduct exhaustive search of all flight paths between two cities
    private static void searchPaths(Vertex startingNode, String terminal, ArrayList<String> notVisited, Stack<Vertex> currentPath, LinkedList<Path> paths) {
        notVisited.remove(startingNode.getVertexName());

        for (int i = 0; i < startingNode.getNumEdges(); i++) {
            Edge currentEdge = startingNode.getEdge(i);

            if (notVisited.contains(currentEdge.getDestination())) {
                currentPath.push(Graph.findVertex(currentEdge.getDestination()));

                if (currentEdge.getDestination().equals(terminal)) {
                    paths.add(new Path(currentPath));
                }

                else {
                    searchPaths(Graph.findVertex(currentEdge.getDestination()), terminal, notVisited, currentPath, paths);
                }

                currentPath.pop();
            }
        }

        notVisited.add(startingNode.getVertexName());

    }

    // Finds three smallest paths based on a sorting preference in a LinkedList of paths
    public static LinkedList<Path> findBestPaths(LinkedList<Path> paths, String preference) {
        LinkedList<Path> bestPaths = new LinkedList<>();
        int counter = 0;
        while (counter < 3 && paths.size() > 0) {
            int smallest = Integer.MAX_VALUE;
            int smallestPathIndex = -1;
            for (int i = 0; i < paths.size(); i++) {
                if (preference.equals("T")) {
                    if (paths.get(i).getPathTime() < smallest) {
                        smallest = paths.get(i).getPathTime();
                        smallestPathIndex = i;
                    }
                }
                else {
                    if (paths.get(i).getPathCost() < smallest) {
                        smallest = paths.get(i).getPathCost();
                        smallestPathIndex = i;
                    }
                }
            }
            bestPaths.add(paths.get(smallestPathIndex));
            paths.remove(smallestPathIndex);
            counter++;
        }

        return bestPaths;
    }
}
