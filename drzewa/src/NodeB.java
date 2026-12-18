public class NodeB {
    int[] key;
    NodeB[] next;
    int k;
    int m;

    NodeB root;

    NodeB(int m) {
        this.key = new int[2 * m + 1];
        this.next = new NodeB[2 * m + 2];
        this.k = 0;
    }


    boolean isLeaf() {
        return next[0] == null;
    }

    int findPos(int v) {
        int i = 0;
        while (i < k && key[i] < v) {
            i++;
        }
        return i;
    }

    void insertAt(int idx, int v, NodeB rightChild) {
        for (int j = k; j > idx; j--) {
            key[j] = key[j - 1];
            next[j + 1] = next[j];
        }
        key[idx] = v;
        next[idx + 1] = rightChild;
        k++;
    }

    void removeAt(int idx) {
        for (int j = idx; j < k - 1; j++) {
            key[j] = key[j + 1];
            next[j + 1] = next[j + 2];
        }
        next[k] = null;
        k--;
    }

    record SearchResult(NodeB p, int i) {}


    // dla B-drzew rzedu 2

    SearchResult search(int v) {
        NodeB p = root;
        while (p != null) {
            int i;
            for (i = 0; i < p.k; i++) {
                if (p.key[i] == v) {
                    return new SearchResult(p, i);
                }
                if (p.key[i] > v) {
                    break;
                }
            }
            p = p.next[i];
        }
        return new SearchResult(null, -1);
    }

    record SplitResult(int midKey, NodeB right) {}

    public void insert(int v) {
        if (root == null) {
            root = new NodeB(m);
            root.insertAt(0, v, null);
            return;
        }
        SplitResult sr = insertRec(root, v);
        if (sr != null) {
            NodeB newRoot = new NodeB(m);
            newRoot.next[0] = root;
            newRoot.insertAt(0, sr.midKey(), sr.right());
            root = newRoot;
        }
    }

    private SplitResult insertRec(NodeB p, int v) {
        int i = p.findPos(v);
        if (i < p.k && p.key[i] == v) {
            return null;
        }

        if (p.isLeaf()) {
            p.insertAt(i, v, null);
        } else {
            SplitResult sr = insertRec(p.next[i], v);
            if (sr == null) {
                return null;
            }
            p.insertAt(i, sr.midKey(), sr.right());
        }

        return (p.k > 2 * m) ? split(p) : null;
    }

    private SplitResult split(NodeB p) {
        NodeB right = new NodeB(m);
        int midKey = p.key[m];
        right.next[0] = p.next[m + 1];
        p.next[m + 1] = null;

        for (int j = 0; j < m; j++) {
            right.insertAt(j, p.key[m + 1 + j], p.next[m + 2 + j]);
            p.next[m + 2 + j] = null;
        }
        p.k = m;
        return new SplitResult(midKey, right);
    }

    public void delete(int v) {
        if (root == null) {
            return;
        }
        deleteRec(root, v);
        if (root.k == 0) {
            root = root.next[0];
        }
    }

    private void deleteRec(NodeB p, int v) {
        int i = p.findPos(v);

        if (i < p.k && p.key[i] == v) {
            if (p.isLeaf()) {
                p.removeAt(i);
                return;
            }
            NodeB succ = p.next[i + 1];
            while (!succ.isLeaf()) {
                succ = succ.next[0];
            }
            p.key[i] = succ.key[0];
            deleteRec(p.next[i + 1], succ.key[0]);
            if (p.next[i + 1].k < m) {
                fixUnderflow(p, i + 1);
            }
        } else if (!p.isLeaf()) {
            deleteRec(p.next[i], v);
            if (p.next[i].k < m) {
                fixUnderflow(p, i);
            }
        }
    }

    private void fixUnderflow(NodeB parent, int idx) {
        if (idx > 0 && parent.next[idx - 1].k > m) {
            rebalance(parent, idx - 1);
        } else if (idx < parent.k && parent.next[idx + 1].k > m) {
            rebalance(parent, idx);
        } else if (idx > 0) {
            merge(parent, idx - 1);
        } else {
            merge(parent, idx);
        }
    }

    private void rebalance(NodeB parent, int idx) {
        NodeB left = parent.next[idx];
        NodeB right = parent.next[idx + 1];
        int target = (left.k + right.k) / 2;

        while (left.k < target) {
            left.insertAt(left.k, parent.key[idx], right.next[0]);
            parent.key[idx] = right.key[0];
            right.next[0] = right.next[1];
            right.removeAt(0);
        }

        while (right.k < target) {
            NodeB movedChild = left.next[left.k];
            right.insertAt(0, parent.key[idx], right.next[0]);
            right.next[0] = movedChild;
            parent.key[idx] = left.key[left.k - 1];
            left.removeAt(left.k - 1);
        }
    }

    private void merge(NodeB parent, int idx) {
        NodeB left = parent.next[idx];
        NodeB right = parent.next[idx + 1];

        left.insertAt(left.k, parent.key[idx], right.next[0]);
        for (int j = 0; j < right.k; j++) {
            left.insertAt(left.k, right.key[j], right.next[j + 1]);
        }
        parent.removeAt(idx);
    }



}
