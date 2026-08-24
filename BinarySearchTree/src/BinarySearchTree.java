public class BinarySearchTree {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    static class BinarySearch {
        private Node root;

        public void insert(int value) {
            root = insert(root, value);
        }

        private Node insert(Node node, int value) {
            if (node == null) {
                return new Node(value);
            }

            if (value < node.value) {
                node.left = insert(node.left, value);
            } else if (value > node.value) {
                node.right = insert(node.right, value);
            }

            return node;
        }

        public boolean contains(int value) {
            return contains(root, value);
        }

        private boolean contains(Node node, int value) {
            if (node == null) {
                return false;
            }

            System.out.println("Visitando nó: " + node.value);

            if (value == node.value) {
                return true;
            }

            if (value < node.value) {
                return contains(node.left, value);
            }

            return contains(node.right, value);
        }
    }

    public static void main(String[] args) {

        BinarySearch tree = new BinarySearch();

        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        tree.insert(40);
        tree.insert(50);
        //// alterar a ordem pra mostrar a alteracao do O
//        tree.insert(30);
//        tree.insert(20);
//        tree.insert(40);
//        tree.insert(10);
//        tree.insert(25);
//        tree.insert(35);
//        tree.insert(50);

        boolean found = tree.contains(50);

        System.out.println("Encontrado: " + found);
    }
}