import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Graph {
    static LinkedList<Vertex> graph;

    // Constructor, initializes LinkedLists
    public Graph(String input) {
        graph = new LinkedList<>();
        initializeGraph(input);
    }

    // Processes sample data to create vertices and edges, places vertices within LinkedList
    private void initializeGraph(String input) {
        try {
            File file = new File(input);
            Scanner reader = new Scanner(file);
            int end = reader.nextInt();
            reader.nextLine();

            for (int i = 0; i < end; i++) {
                String line = reader.nextLine();
                Scanner lineReader = new Scanner(line);
                lineReader.useDelimiter("\\|");

                String first = lineReader.next();
                String second = lineReader.next();
                int cost = lineReader.nextInt();
                int time = lineReader.nextInt();

                if (hasVertex(first))
                    findVertex(first).addEdge(second, cost, time);
                else
                    graph.add(new Vertex(first, second, cost, time));

                if (hasVertex(second))
                    findVertex(second).addEdge(first, cost, time);
                else
                    graph.add(new Vertex(second, first, cost, time));
            }
        }

        catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }

    // Processes request data and calls relevant method to find the best paths and output them
    public void initializeAndProcessRequests(String request) {
        try {
            File file = new File(request);
            Scanner reader = new Scanner(file);
            int end = reader.nextInt();
            reader.nextLine();
            FileWriter myWriter = new FileWriter("output.txt");
            for (int i = 0; i < end; i++) {
                String line = reader.nextLine();
                Scanner lineReader = new Scanner(line);
                lineReader.useDelimiter("\\|");
                String start = lineReader.next();
                String terminal = lineReader.next();
                String type = lineReader.next();
                LinkedList<Path> possiblePaths = PathCalculator.calculatePaths(start, terminal);
                LinkedList<Path> bestPaths = PathCalculator.findBestPaths(possiblePaths, type);
                if (type.equals("T"))
                    createOutputFile(bestPaths, i, start, terminal,"Time", myWriter);
                else
                    createOutputFile(bestPaths, i, start, terminal,"Cost", myWriter);
            }
            myWriter.flush();
            myWriter.close();
        }
        catch (FileNotFoundException e){
            System.out.println("File not found: " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }
    }

    // Checks if the graph has a vertex already
    private boolean hasVertex(String start) {
        for (Vertex vertex : graph) {
            if (vertex.getVertexName().equals(start))
                return true;
        }

        return false;
    }

    // Receives a vertex name and returns the appropriate vertex object
    public static Vertex findVertex(String start) {
        for (Vertex vertex : graph) {
            if (vertex.getVertexName().equals(start))
                return vertex;
        }
        return graph.get(0);
    }

    // Formats data and outputs to both an output.txt file and the console
    private void createOutputFile(LinkedList<Path> paths, int numFlight, String start, String terminal, String preference, FileWriter myWriter) {
        try {
            myWriter.write("Flight " + (numFlight + 1) + ": " + start + ", " + terminal + " (" + preference + ")\n");
            System.out.print("Flight " + (numFlight + 1) + ": " + start + ", " + terminal + " (" + preference + ")\n");

            if (paths.size() == 0) {
                myWriter.write("No available flights found.\n\n");
                System.out.print("No available flights found.\n\n");
                return;
            }

            for (int j = 0; j < paths.size(); j++) {
                myWriter.write(paths.get(j).getOutput(j));
                System.out.print(paths.get(j).getOutput(j));
            }
            myWriter.write("\n");
            System.out.print("\n");
        }
        catch (IOException e) {
            System.out.println("An Error occurred.");
            e.printStackTrace();
        }
    }
}
