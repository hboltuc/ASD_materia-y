public class NodeSplay {
    int key;
    NodeSplay left;
    NodeSplay right;

    NodeSplay root;

    public NodeSplay(int key) {
        this.key = key;
    }

    private record DeleteResult(NodeSplay removed, NodeSplay newRoot){} // zwraca usuwany element i nowy korzen

    NodeSplay rotateRight(NodeSplay p) {
        NodeSplay x = p.left;
        p.left = x.right;
        x.right = p;
        return x;
    }

    NodeSplay rotateLeft(NodeSplay p) {
        NodeSplay x = p.right;
        p.right = x.left;
        x.left = p;
        return x;
    }

    NodeSplay splay(NodeSplay root, int key) {
        if (root == null || root.key == key) {
            return root;
        }

        if (key < root.key) {
            if (root.left == null) {
                return root;
            }
            if (key < root.left.key) {
                root.left.left = splay(root.left.left, key);
                root = rotateRight(root);
            } else if (key > root.left.key) {
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null) {
                    root.left = rotateLeft(root.left);
                }
            }
            return (root.left == null) ? root : rotateRight(root);
        } else {
            if (root.right == null) {
                return root;
            }
            if (key < root.right.key) {
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null) {
                    root.right = rotateRight(root.right);
                }
            } else if (key > root.right.key) {
                root.right.right = splay(root.right.right, key);
                root = rotateLeft(root);
            }
            return (root.right == null) ? root : rotateLeft(root);
        }
    }


    DeleteResult delete(int v, NodeSplay root) {
        if (root == null) {
            return new DeleteResult(null, null);
        }

        root = splay(root, v);
        if (root.key != v) {
            return new DeleteResult(null, root);
        }

        NodeSplay removed = root;
        NodeSplay newRoot;

        if (root.left == null) {
            newRoot = root.right;
        } else if (root.right == null) {
            newRoot = root.left;
        } else {
            newRoot = splay(root.left, v);
            newRoot.right = root.right;
        }

        removed.left = null;
        removed.right = null;
        return new DeleteResult(removed, newRoot);
    }


    NodeSplay search (int v) {
        if(root == null) return null;
        root = splay(root, v);
        if(root.key == v) return root;
        else
            return null;
    }


    NodeSplay insert(int v, NodeSplay root) {
        if (root == null) {
            return new NodeSplay(v);
        }

        root = splay(root, v);
        if (root.key == v) {
            return root;
        }

        NodeSplay n = new NodeSplay(v);
        if (v < root.key) {
            n.left = root.left;
            n.right = root;
            root.left = null;
        } else {
            n.right = root.right;
            n.left = root;
            root.right = null;
        }
        return n;
    }
}
