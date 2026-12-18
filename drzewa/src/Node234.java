class Node234 {
    int key;
    Node234 left;
    Node234 right;
    boolean leftH;
    boolean rightH;

    Node234(int key) {
        this.key = key;
    }

    boolean is4Node() {
        return leftH && rightH;
    }

    Node234 root;

    public Node234 search(int v) {
        Node234 p = root;
        while (p != null && p.key != v) {
            p = (v < p.key) ? p.left : p.right;
        }
        return p;
    }

    public void insert(int v) {
        if (root == null) {
            root = new Node234(v);
            return;
        }

        Node234 great = null;
        Node234 grand = null;
        Node234 parent = null;
        Node234 curr = root;

        while (curr != null) {
            if (curr.is4Node()) {
                curr.leftH = false;
                curr.rightH = false;

                if (parent != null) {
                    if (curr == parent.left) {
                        parent.leftH = true;
                    } else {
                        parent.rightH = true;
                    }

                    if (hasDoubleHorizontal(grand, parent)) {
                        Node234 top = rotate(grand, parent, curr);
                        attach(great, grand, top);
                        if (top == curr) {
                            parent = great;
                            grand = null;
                        } else {
                            grand = great;
                        }
                    }
                }
            }

            if (v == curr.key) {
                return;
            }

            great = grand;
            grand = parent;
            parent = curr;
            curr = (v < curr.key) ? curr.left : curr.right;
        }

        Node234 node = new Node234(v);
        if (v < parent.key) {
            parent.left = node;
            parent.leftH = true;
        } else {
            parent.right = node;
            parent.rightH = true;
        }

        if (hasDoubleHorizontal(grand, parent)) {
            Node234 top = rotate(grand, parent, node);
            attach(great, grand, top);
        }
    }

    private boolean hasDoubleHorizontal(Node234 grand, Node234 parent) {
        if (grand == null) {
            return false;
        }
        return (parent == grand.left && grand.leftH) || (parent == grand.right && grand.rightH);
    }

    private Node234 rotate(Node234 g, Node234 p, Node234 c) {
        if (p == g.left && c == p.left) {
            g.left = p.right;
            p.right = g;
            g.leftH = false;
            p.rightH = true;
            return p;
        }
        if (p == g.right && c == p.right) {
            g.right = p.left;
            p.left = g;
            g.rightH = false;
            p.leftH = true;
            return p;
        }
        if (p == g.left && c == p.right) {
            p.right = c.left;
            g.left = c.right;
            c.left = p;
            c.right = g;
            p.rightH = false;
            g.leftH = false;
            c.leftH = true;
            c.rightH = true;
            return c;
        }
        g.right = c.left;
        p.left = c.right;
        c.left = g;
        c.right = p;
        g.rightH = false;
        p.leftH = false;
        c.leftH = true;
        c.rightH = true;
        return c;
    }

    private void attach(Node234 great, Node234 oldGrand, Node234 newTop) {
        if (great == null) {
            root = newTop;
        } else if (great.left == oldGrand) {
            great.left = newTop;
        } else {
            great.right = newTop;
        }
    }

    record BuildResult(Node234 node, int h) {}

    public Node234 avlTo234(NodeAvl root) {
        return build234(root).node();
    }

    private BuildResult build234(NodeAvl p) {
        if (p == null) {
            return new BuildResult(null, 0);
        }
        BuildResult l = build234(p.left);
        BuildResult r = build234(p.right);
        int h = 1 + Math.max(l.h(), r.h());

        Node234 node = new Node234(p.key);
        node.left = l.node();
        node.right = r.node();
        node.leftH = (h % 2 == 0) && (l.h() % 2 == 1);
        node.rightH = (h % 2 == 0) && (r.h() % 2 == 1);
        return new BuildResult(node, h);
    }

    class NodeRb {
        int key;
        NodeRb left;
        NodeRb right;
        boolean isRed;

        NodeRb(int key, boolean isRed) {
            this.key = key;
            this.isRed = isRed;
        }
    }

    public NodeRb tree234ToRb(Node234 root) {
        return buildRb(root, false);
    }

    private NodeRb buildRb(Node234 p, boolean isRed) {
        if (p == null) {
            return null;
        }
        NodeRb node = new NodeRb(p.key, isRed);
        node.left = buildRb(p.left, p.leftH);
        node.right = buildRb(p.right, p.rightH);
        return node;
    }
}