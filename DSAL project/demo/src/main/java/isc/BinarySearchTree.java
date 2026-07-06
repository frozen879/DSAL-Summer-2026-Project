package isc;

import java.util.List;

public interface BinarySearchTree<T extends Comparable<T>> {
 public void insert(T value);
    public int delete(T value);

    public List<T> inOrder();

    public List<T> preOrder();

    public List<T> postOrder();

    public int size();

    public int height();
}