## Overview

This project implements a flight planner that finds all possible flight paths between two cities and selects the **three smallest paths** based on cost or time.  

The system is designed using an adjacency list representation of a graph, and it includes custom classes for graph elements, path handling, and path calculations.

---

## Overall Design

### Representation of Flight Paths
- The map of flight paths is represented as a **graph** using adjacency lists.  
- Each **Vertex** object stores the name of the city and a linked list of **Edge** objects.  
- Each **Edge** object stores three components:  
  - the terminal vertex (destination city)  
  - the cost of the edge  
  - the time of the edge  

---

### Algorithm to Find All Paths
- The search begins at the starting node using a process similar to **depth-first search (DFS)**.  
- An arbitrary terminal node is chosen repeatedly until either a dead end or the destination city is reached.  
- A **stack** keeps track of the current path of visited nodes.  
- If the destination city is reached, the path is saved into a LinkedList.  
- If a dead end is reached, the stack backtracks until a new path is available.  
- An **ArrayList** of unvisited vertices ensures unique paths are explored.  

---

### Algorithm to Find the Three Smallest Paths
- After generating all possible paths, the program iterates through the path list up to three times (or until empty).  
- In each iteration:  
  1. The **smallest path** is found (by cost or time).  
  2. It is added to the list of best paths.  
  3. It is removed from the main path list.  
- The result is the three smallest unique paths between the starting and destination cities.  

---

## Program Structure

The program consists of **five core classes** (excluding `main`):  

### Graph
- Holds a linked list of vertices.  
- Processes input (sample data and requests).  
- Creates the final output.  
- Provides helper methods for other classes.  

### Vertex
- Holds a linked list of edges.  
- Provides operations for retrieving vertex and edge data.  

### Edge
- Stores destination vertex, edge cost, and edge time.  
- Provides methods to access this data.  

### Path
- Represents a path from a starting vertex to an ending vertex.  
- Provides methods to calculate total cost and time.  
- Includes helper methods for output formatting.  

### PathCalculator
- Contains only static methods.  
- Generates exhaustive lists of paths.  
- Selects the best three paths using the algorithms described above.  
