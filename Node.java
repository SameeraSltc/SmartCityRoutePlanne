package cityplanner;

// Node class for AVL Tree
public class Node {
    String locationName;
    int height;
    Node left, right;

    public Node(String name) {
        this.locationName = name;
        this.height = 1;
    }
}
