package cityplanner;

import java.util.*;

// Represents the road network between locations
public class Graph {
    // Each location name is a key; its value is a list of connected locations
    private Map<String, List<String>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    // Add a new location (vertex)
    public void addLocation(String location) {
        if (!adjacencyList.containsKey(location)) {
            adjacencyList.put(location, new ArrayList<>());
            System.out.println("Location added: " + location);
        } else {
            System.out.println("Location already exists.");
        }
    }

    // Remove a location and its related roads
    public void removeLocation(String location) {
        if (adjacencyList.containsKey(location)) {
            adjacencyList.remove(location);
            for (List<String> neighbors : adjacencyList.values()) {
                neighbors.remove(location);
            }
            System.out.println("Location removed: " + location);
        } else {
            System.out.println("Location not found.");
        }
    }

    // Add a road (edge) between two locations
    public void addRoad(String from, String to) {
        if (adjacencyList.containsKey(from) && adjacencyList.containsKey(to)) {
            adjacencyList.get(from).add(to);
            adjacencyList.get(to).add(from); // undirected graph
            System.out.println("Road added between " + from + " and " + to);
        } else {
            System.out.println("Both locations must exist first!");
        }
    }

    // Remove a road between two locations
    public void removeRoad(String from, String to) {
        if (adjacencyList.containsKey(from) && adjacencyList.containsKey(to)) {
            adjacencyList.get(from).remove(to);
            adjacencyList.get(to).remove(from);
            System.out.println("Road removed between " + from + " and " + to);
        } else {
            System.out.println("Invalid locations!");
        }
    }

    // Display all connections (edges)
    public void displayConnections() {
        System.out.println("\n--- All City Connections ---");
        for (String location : adjacencyList.keySet()) {
            System.out.println(location + " -> " + adjacencyList.get(location));
        }
    }

    // Breadth-First Search – uses Queue
    public void bfsTraversal(String start) {
        if (!adjacencyList.containsKey(start)) {
            System.out.println("Start location not found!");
            return;
        }

        System.out.println("\nBFS Traversal from " + start + ":");
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + "  ");

            for (String neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Depth-First Search – uses Stack
    public void dfsTraversal(String start) {
        if (!adjacencyList.containsKey(start)) {
            System.out.println("Start location not found!");
            return;
        }

        System.out.println("\nDFS Traversal from " + start + ":");
        Set<String> visited = new HashSet<>();
        Stack<String> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            String current = stack.pop();

            if (!visited.contains(current)) {
                visited.add(current);
                System.out.print(current + "  ");

                // push neighbors in reverse order for nicer output
                List<String> neighbors = adjacencyList.get(current);
                ListIterator<String> it = neighbors.listIterator(neighbors.size());
                while (it.hasPrevious()) {
                    String n = it.previous();
                    if (!visited.contains(n))
                        stack.push(n);
                }
            }
        }
        System.out.println();
    }

    // Getter for integration
    public Map<String, List<String>> getAdjacencyList() {
        return adjacencyList;
    }
}
