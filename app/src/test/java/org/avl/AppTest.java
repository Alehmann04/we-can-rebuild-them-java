package org.avl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AppTest {

  @Test
  void avlInsertWorks() {
    AVLTree tree = new AVLTree();
    tree.insert(3);
    assertNotNull(tree.root);
  }

  @Test
  void avlRemoveWorks() {
    AVLTree tree = new AVLTree();
    tree.insert(3);
    tree.remove(3);
    assertNull(tree.root);
  }

  @Test
  void avlSerializeWorks() {
    AVLTree tree = new AVLTree();

    tree.insert(3);
    tree.insert(4);
    tree.insert(5);
    tree.insert(6);
    tree.insert(1);
    tree.insert(2);

    assertEquals("4,2,1,X,X,3,X,X,5,X,6,X,X", tree.serialize());
  }

  @Test
  void avlDeserializeWorks() {
    AVLTree tree = new AVLTree();

    tree.insert(3);
    tree.insert(4);
    tree.insert(5);
    tree.insert(6);
    tree.insert(1);
    tree.insert(2);

    String serial = tree.serialize();
    AVLTree new_tree = new AVLTree();
    new_tree.deserialize(serial);
    assertEquals(serial, new_tree.serialize());
  }
}
