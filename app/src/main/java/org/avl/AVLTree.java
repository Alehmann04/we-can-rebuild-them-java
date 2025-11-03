package org.avl;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class AVLTree {

  public class Node {

    public int balance_factor;
    public int key;
    public int height;
    public Node left;
    public Node right;

    public Node(int _key) {
      key = _key;
      height = 1;
      left = null;
      right = null;
    }

    private boolean hasChildren() {
      return (left != null) || (right != null);
    }
  }

  public Node root;

  public AVLTree() {
    root = null;
  }

  public AVLTree(int _key) {
    root = new Node(_key);
  }

  public boolean contains(int _key) {
    return contains(root, _key);
  }

  private boolean contains(Node _node, int _key) {
    if (_node == null) return false;

    if (_key < _node.key) {
      return contains(_node.left, _key);
    }
    if (_key > _node.key) {
      return contains(_node.right, _key);
    }

    return true;
  }

  public int height() {
    return root.height;
  }

  public int height(Node _node) {
    return (_node == null) ? 0 : _node.height;
  }

  public void print() {
    System.out.println(serialize());
  }

  public String serialize() {
    String data = serialize(root);
    data = data.substring(0, data.length() - 1);
    return data;
  }

  private String serialize(Node _node) {
    if (_node == null) {
      return "X,";
    }

    String left_serial = serialize(_node.left);
    String right_serial = serialize(_node.right);
    return _node.key + "," + left_serial + right_serial;
  }

  public void deserialize(String _serial) {
    Queue<String> _remaining_keys = new LinkedList<>();
    _remaining_keys.addAll(Arrays.asList(_serial.split(",")));
    root = deserialize(_remaining_keys);
  }

  private Node deserialize(Queue<String> _remaining_keys) {
    String key = _remaining_keys.poll();
    if (key.equals("X")) {
      return null;
    }
    Node new_node = new Node(Integer.valueOf(key));
    new_node.left = deserialize(_remaining_keys);
    new_node.right = deserialize(_remaining_keys);

    return new_node;
  }

  public void insert(int _key) {
    root = insert(root, _key);
  }

  public void remove(int _key) {
    if (contains(root, _key)) {
      root = remove(root, _key);
    }
  }

  private Node insert(Node _node, int _key) {
    if (_node == null) {
      _node = new Node(_key);
    }
    if (_key < _node.key) {
      _node.left = insert(_node.left, _key);
    } else if (_key > _node.key) {
      _node.right = insert(_node.right, _key);
    }

    _node = update(_node);

    return balance(_node);
  }

  private Node remove(Node _node, int _key) {
    if (_node == null) return null;

    if (_key < _node.key) {
      _node.left = remove(_node.left, _key);
    } else if (_key > _node.key) {
      _node.right = remove(_node.right, _key);
    } else {
      if (_node.left == null) {
        return _node.right;
      } else if (_node.right == null) {
        return _node.left;
      } else {
        if (_node.left.height > _node.right.height) {
          int successorValue = findMax(_node.left);
          _node.key = successorValue;

          _node.left = remove(_node.left, successorValue);
        } else {
          int successorValue = findMin(_node.right);
          _node.key = successorValue;

          _node.right = remove(_node.right, successorValue);
        }
      }
    }

    update(_node);

    return balance(_node);
  }

  private Node update(Node _node) {
    int left_node_height = (_node.left == null) ? -1 : _node.left.height;
    int right_node_height = (_node.right == null) ? -1 : _node.right.height;

    _node.height = 1 + Math.max(left_node_height, right_node_height);

    _node.balance_factor = right_node_height - left_node_height;
    return _node;
  }

  private Node balance(Node _node) {
    if (_node.balance_factor == -2) {
      if (_node.left.balance_factor <= 0) {
        return leftLeftCase(_node);
      } else {
        return leftRightCase(_node);
      }
    } else if (_node.balance_factor == +2) {
      if (_node.right.balance_factor >= 0) {
        return rightRightCase(_node);
      } else {
        return rightLeftCase(_node);
      }
    } else {
      return _node;
    }
  }

  private Node leftLeftCase(Node _node) {
    return rightRotate(_node);
  }

  private Node leftRightCase(Node _node) {
    _node.left = leftRotate(_node.left);
    return leftLeftCase(_node);
  }

  private Node rightRightCase(Node _node) {
    return leftRotate(_node);
  }

  private Node rightLeftCase(Node _node) {
    _node.right = rightRotate(_node.right);
    return rightRightCase(_node);
  }

  private Node rightRotate(Node _node) {
    Node newParent = _node.left;
    _node.left = newParent.right;
    newParent.right = _node;
    update(_node);
    update(newParent);
    return newParent;
  }

  private Node leftRotate(Node _node) {
    Node newParent = _node.right;
    _node.right = newParent.left;
    newParent.left = _node;
    update(_node);
    update(newParent);
    return newParent;
  }

  private int findMin(Node _node) {
    while (_node.left != null) {
      _node = _node.left;
    }
    return _node.key;
  }

  private int findMax(Node _node) {
    while (_node.right != null) {
      _node = _node.right;
    }
    return _node.key;
  }
}
