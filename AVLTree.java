package cityplanner;

public class AVLTree {
    private Node root;

    // Public insert method
    public void insert(String locationName) {
        root = insertRec(root, locationName);
    }

    // Recursive insert
    private Node insertRec(Node node, String locationName) {
        if (node == null)
            return new Node(locationName);

        if (locationName.compareToIgnoreCase(node.locationName) < 0)
            node.left = insertRec(node.left, locationName);
        else if (locationName.compareToIgnoreCase(node.locationName) > 0)
            node.right = insertRec(node.right, locationName);
        else
            return node; // duplicate ignored

        // Update height
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // Balance factor and rotations
        int balance = getBalance(node);

        // Left Left
        if (balance > 1 && locationName.compareToIgnoreCase(node.left.locationName) < 0)
            return rotateRight(node);

        // Right Right
        if (balance < -1 && locationName.compareToIgnoreCase(node.right.locationName) > 0)
            return rotateLeft(node);

        // Left Right
        if (balance > 1 && locationName.compareToIgnoreCase(node.left.locationName) > 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right Left
        if (balance < -1 && locationName.compareToIgnoreCase(node.right.locationName) < 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    private int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    private int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Display locations in sorted order
    public void displayInOrder() {
        System.out.println("\n--- All Locations (AVL Tree) ---");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.print(node.locationName + "  ");
            inorderRec(node.right);
        }
    }
}
