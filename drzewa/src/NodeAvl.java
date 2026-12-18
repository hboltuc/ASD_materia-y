import org.w3c.dom.Node;

public class NodeAvl {
    int key;
    int bl;
    NodeAvl left;
    NodeAvl right;
    NodeAvl root;

    public NodeAvl(int key) {
        this.key = key;
    }

    //rotacje
    // 1. Rotacja LL
    NodeAvl LL(NodeAvl root) {
        NodeAvl z = root;
        NodeAvl x = z.left;
        NodeAvl B = x.right;

        x.right = z;
        z.left = B;
        if (x.bl == 0) {
            z.bl = 1;
            x.bl = -1;
        } else {
            z.bl = 0;
            x.bl = 0;
        }
        return x;
    }

    // 2. Rotacja RR
    NodeAvl RR(NodeAvl root) {
        NodeAvl z = root;
        NodeAvl x = z.right;
        NodeAvl B = x.left;

        x.left = z;
        z.right = B;

        if (x.bl == 0) {
            z.bl = -1;
            x.bl = 1;
        } else {
            z.bl = 0;
            x.bl = 0;
        }
        return x;
    }

    // 3. Rotacja LR
    NodeAvl LR(NodeAvl root) {
        NodeAvl z = root;
        NodeAvl x = z.left;
        NodeAvl y = x.right;
        NodeAvl B = y.left;
        NodeAvl C = y.right;

        y.left = x;
        y.right = z;
        x.right = B;
        z.left = C;

        if (y.bl == 1) {
            x.bl = 0;
            z.bl = -1;
        } else if (y.bl == -1) {
            x.bl = 1;
            z.bl = 0;
        } else { // y.bl == 0
            x.bl = 0;
            z.bl = 0;
        }
        y.bl = 0;
        return y;
    }

    // 4. Rotacja RL
    NodeAvl RL(NodeAvl root) {
        NodeAvl z = root;
        NodeAvl x = z.right;
        NodeAvl y = x.left;
        NodeAvl B = y.left;
        NodeAvl C = y.right;

        y.left = z;
        y.right = x;
        z.right = B;
        x.left = C;

        if (y.bl == 1) {
            z.bl = 0;
            x.bl = -1;
        } else if (y.bl == -1) {
            z.bl = 1;
            x.bl = 0;
        } else { // y.bl == 0
            z.bl = 0;
            x.bl = 0;
        }
        y.bl = 0;
        return y;
    }

    public void insert(int v) {
        boolean[] h = {false}; // flaga czy wysokosc wzrosla
        root = insert(v, root, h);
    }

    private NodeAvl insert(int v, NodeAvl node, boolean[] h) {
        if (node == null) {
            h[0] = true;
            return new NodeAvl(v);
        }

        if (v < node.key) {
            node.left = insert(v, node.left, h);
            if (h[0]) {
                switch (node.bl) {
                    case 1:
                        if (node.left.bl == 1 || node.left.bl == 0) {
                            node = LL(node);
                        } else {
                            node = LR(node);
                        }
                        h[0] = false;
                        break;
                    case 0:
                        node.bl = 1;
                        break;
                    case -1:
                        node.bl = 0;
                        h[0] = false;
                        break;
                }
            }
        } else if (v > node.key) {
            node.right = insert(v, node.right, h);
            if (h[0]) {
                switch (node.bl) {
                    case 1:
                        node.bl = 0;
                        h[0] = false;
                        break;
                    case 0:
                        node.bl = -1;
                        break;
                    case -1:
                        if (node.right.bl == -1 || node.right.bl == 0) {
                            node = RR(node);
                        } else {
                            node = RL(node);
                        }
                        h[0] = false;
                        break;
                }
            }
        }
        return node;
    }
    public void delete(int v) {
        boolean[] h = {false};
        root = delete(v, root, h);
    }

    private NodeAvl delete(int v, NodeAvl node, boolean[] h) {
        if (node == null) {
            return null;
        }

        if (v < node.key) {
            node.left = delete(v, node.left, h);
            if (h[0]) {
                node = balanceL(node, h);
            }
        } else if (v > node.key) {
            node.right = delete(v, node.right, h);
            if (h[0]) {
                node = balanceR(node, h);
            }
        } else {
            if (node.left == null) {
                h[0] = true;
                return node.right;
            } else if (node.right == null) {
                h[0] = true;
                return node.left;
            } else {
                NodeAvl minRight = findMin(node.right);
                node.key = minRight.key;
                node.right = delete(minRight.key, node.right, h);
                if (h[0]) {
                    node = balanceR(node, h);
                }
            }
        }
        return node;
    }

    private NodeAvl findMin(NodeAvl node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private NodeAvl balanceL(NodeAvl node, boolean[] h) {
        switch (node.bl) {
            case 1:
                node.bl = 0;
                break;
            case 0:
                node.bl = -1;
                h[0] = false;
                break;
            case -1:
                NodeAvl p = node.right;
                if (p.bl <= 0) {
                    if (p.bl == 0) {
                        h[0] = false;
                    }
                    node = RR(node);
                } else {
                    node = RL(node);
                }
                break;
        }
        return node;
    }

    private NodeAvl balanceR(NodeAvl node, boolean[] h) {
        switch (node.bl) {
            case -1:
                node.bl = 0;
                break;
            case 0:
                node.bl = 1;
                h[0] = false;
                break;
            case 1:
                NodeAvl p = node.left;
                if (p.bl >= 0) {
                    if (p.bl == 0) {
                        h[0] = false;
                    }
                    node = LL(node);
                } else {
                    node = LR(node);
                }
                break;
        }
        return node;
    }

    int checkAvl(NodeAvl node, NodeList bad) {
        if (node == null) return -1;
        int hL = checkAvl(node.left, bad);
        int hR = checkAvl(node.right, bad);

        if (Math.abs(hL - hR) > 1) bad.add(node);
        return 1 + Math.max(hL, hR);
    }

    public NodeAvl bstToAvl(NodeAvl root) {
        int n = countNodes(root);
        if (n == 0) {
            return null;
        }
        NodeAvl[] nodes = new NodeAvl[n];
        fillInOrder(root, nodes, new int[]{0});
        NodeAvl newRoot = buildBalanced(nodes, 0, n - 1);
        recalculateBl(newRoot);
        return newRoot;
    }

    private int countNodes(NodeAvl node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    private void fillInOrder(NodeAvl node, NodeAvl[] nodes, int[] index) {
        if (node == null) {
            return;
        }
        fillInOrder(node.left, nodes, index);
        nodes[index[0]++] = node;
        fillInOrder(node.right, nodes, index);
    }

    private NodeAvl buildBalanced(NodeAvl[] nodes, int left, int right) {
        if (left > right) {
            return null;
        }
        int mid = left + (right - left) / 2;
        NodeAvl node = nodes[mid];
        node.left = buildBalanced(nodes, left, mid - 1);
        node.right = buildBalanced(nodes, mid + 1, right);
        return node;
    }

    public int recalculateBl(NodeAvl node) {
        if (node == null) {
            return -1;
        }
        int hL = recalculateBl(node.left);
        int hR = recalculateBl(node.right);
        node.bl = hL - hR;
        return 1 + Math.max(hL, hR);
    }

}
