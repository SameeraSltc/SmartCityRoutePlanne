package cityplanner;

import java.util.Scanner;

public class SmartCityApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Graph graph = new Graph();
        AVLTree tree = new AVLTree();

        int choice;

        do {
            System.out.println("\n--- Smart City Route Planner ---");
            System.out.println("1. Add a new location");
            System.out.println("2. Remove a location");
            System.out.println("3. Add a road between locations");
            System.out.println("4. Remove a road");
            System.out.println("5. Display all connections");
            System.out.println("6. Display all locations (using AVL Tree)");
            System.out.println("7. Traverse routes using BFS (Queue)");
            System.out.println("8. Traverse routes using DFS (Stack)");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Invalid input! Enter a number: ");
                input.next();
            }

            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter location name: ");
                    String loc = input.nextLine().trim();
                    if (!loc.isEmpty()) {
                        graph.addLocation(loc);
                        tree.insert(loc);
                    } else {
                        System.out.println("Empty name not allowed.");
                    }
                    break;

                case 2:
                    System.out.print("Enter location name to remove: ");
                    String rem = input.nextLine().trim();
                    if (!rem.isEmpty()) {
                        graph.removeLocation(rem);
                        // Tree rebuild before next display
                    } else {
                        System.out.println("Empty name not allowed.");
                    }
                    break;

                case 3:
                    System.out.print("Enter first location: ");
                    String from = input.nextLine().trim();
                    System.out.print("Enter second location: ");
                    String to = input.nextLine().trim();
                    graph.addRoad(from, to);
                    break;

                case 4:
                    System.out.print("Enter first location: ");
                    String f = input.nextLine().trim();
                    System.out.print("Enter second location: ");
                    String t = input.nextLine().trim();
                    graph.removeRoad(f, t);
                    break;

                case 5:
                    graph.displayConnections();
                    break;

                case 6:
                    // Rebuild AVL tree from graph for accurate data
                    tree = new AVLTree();
                    for (String name : graph.getAdjacencyList().keySet()) {
                        tree.insert(name);
                    }
                    tree.displayInOrder();
                    break;

                case 7:
                    System.out.print("Enter starting location for BFS: ");
                    String bfsStart = input.nextLine().trim();
                    graph.bfsTraversal(bfsStart);
                    break;

                case 8:
                    System.out.print("Enter starting location for DFS: ");
                    String dfsStart = input.nextLine().trim();
                    graph.dfsTraversal(dfsStart);
                    break;

                case 9:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 9);

        input.close();
    }
}
