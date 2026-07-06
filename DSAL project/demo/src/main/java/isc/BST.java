package isc;

import java.util.ArrayList;
import java.util.List;

public class BST<T extends Comparable<T>> implements BinarySearchTree<T> {

    private class Node {
        T data;
        Node left;
        Node right;

        Node(T data) {
            this.data = data;
        }
    }

    private Node root;
    private int size;

    public BST() {
        root = null;
        size = 0;
    }

    @Override
    public void insert(T value) {
        root = insert(root, value);
    }

    private Node insert(Node node, T value) {
        if (node == null) {
            size++;
            return new Node(value);
        }

        int compare = value.compareTo(node.data);

        if (compare <= 0) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }

        return node;
    }

    @Override
    public int delete(T value) {
        int removed = 0;

        while (contains(value)) {
            root = deleteNode(root, value);
            removed++;
        }

        return removed;
    }

    private boolean contains(T value) {
        return contains(root, value);
    }

    private boolean contains(Node node, T value) {
        if (node == null) {
            return false;
        }

        int compare = value.compareTo(node.data);

        if (compare == 0) {
            return true;
        }

        if (compare <= 0) {
            return contains(node.left, value);
        } else {
            return contains(node.right, value);
        }
    }

    private Node deleteNode(Node node, T value) {
        if (node == null) {
            return null;
        }

        int compare = value.compareTo(node.data);

        if (compare < 0) {
            node.left = deleteNode(node.left, value);
        } else if (compare > 0) {
            node.right = deleteNode(node.right, value);
        } else {
            if (node.left == null) {
                size--;
                return node.right;
            }

            if (node.right == null) {
                size--;
                return node.left;
            }

            Node min = findMin(node.right);
            node.data = min.data;
            node.right = deleteMin(node.right);
            size--;
        }

        return node;
    }

    private Node findMin(Node node) {
        if (node.left == null) {
            return node;
        }

        return findMin(node.left);
    }

    private Node deleteMin(Node node) {
        if (node.left == null) {
            return node.right;
        }

        node.left = deleteMin(node.left);
        return node;
    }

    @Override
    public List<T> inOrder() {
        List<T> values = new ArrayList<T>();
        inOrder(root, values);
        return values;
    }

    private void inOrder(Node node, List<T> values) {
        if (node == null) {
            return;
        }

        inOrder(node.left, values);
        values.add(node.data);
        inOrder(node.right, values);
    }

    @Override
    public List<T> preOrder() {
        List<T> values = new ArrayList<T>();
        preOrder(root, values);
        return values;
    }

    private void preOrder(Node node, List<T> values) {
        if (node == null) {
            return;
        }

        values.add(node.data);
        preOrder(node.left, values);
        preOrder(node.right, values);
    }

    @Override
    public List<T> postOrder() {
        List<T> values = new ArrayList<T>();
        postOrder(root, values);
        return values;
    }

    private void postOrder(Node node, List<T> values) {
        if (node == null) {
            return;
        }

        postOrder(node.left, values);
        postOrder(node.right, values);
        values.add(node.data);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int height() {
        return height(root);
    }

    private int height(Node node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        if (leftHeight > rightHeight) {
            return leftHeight + 1;
        } else {
            return rightHeight + 1;
        }
    }
}