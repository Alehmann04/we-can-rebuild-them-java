package org.avl;

public class App {

  public static void main(String[] args) {
    AVLTree tree = new AVLTree();

    tree.insert(3);
    tree.insert(4);
    tree.insert(5);
    tree.insert(6);
    tree.insert(1);
    tree.insert(2);

    String serial = tree.serialize();
    System.out.println(serial);

    AVLTree new_tree = new AVLTree();
    new_tree.deserialize(serial);
    System.out.println(new_tree.serialize());
  }
}
