public class Node23 { // rownowazne b-drzewom rzedu 1
    int key;
    boolean horizontal;
    Node23 left;
    Node23 right;
    Node23 root;

    Node23(int key) {
        this.key = key;
    }

    public Node23 search(int v) {
        Node23 p = root;
        while (p != null && p.key != v) {
            p = (v < p.key) ? p.left : p.right;
        }
        return p;
    }

    public void inOrder(Node23 p) {
        if (p == null) {
            return;
        }
        inOrder(p.left);
        System.out.print(p.key + " ");
        inOrder(p.right);
    }
    private Node23 rotA(Node23 a) {
        Node23 x = a.left;
        a.left = x.right;
        x.right = a;
        x.horizontal = true;
        a.horizontal = false;
        return x;
    }

    private Node23 rotB(Node23 a) {
        a.horizontal = true;
        a.right.horizontal = false;
        return a;
    }

    private Node23 rotC(Node23 a) {
        a.horizontal = false;
        return a;
    }

    private Node23 rotD(Node23 a) {
        Node23 b = a.right;
        Node23 x = b.left;
        a.right = x.left;
        b.left = x.right;
        x.left = a;
        x.right = b;
        a.horizontal = false;
        b.horizontal = false;
        x.horizontal = false;
        return x;
    }

    private Node23 rotE(Node23 a) {
        Node23 b = a.right;
        a.right = b.left;
        b.left = a;
        a.horizontal = false;
        b.horizontal = false;
        return b;
    }

    public void insert(int v) {
        boolean[] grown = {false};
        root = insertRec(root, v, grown);
    }

    private Node23 insertRec(Node23 p, int v, boolean[] grown) {
        if (p == null) {
            grown[0] = true;
            return new Node23(v);
        }
        if (v == p.key) {
            return p;
        }

        if (!p.horizontal) {
            if (v < p.key) {
                p.left = insertRec(p.left, v, grown);
                if (grown[0]) {
                    p = rotA(p);
                    grown[0] = false;
                }
            } else {
                p.right = insertRec(p.right, v, grown);
                if (grown[0]) {
                    p = rotB(p);
                    grown[0] = false;
                }
            }
        } else {
            if (v < p.key) {
                p.left = insertRec(p.left, v, grown);
                if (grown[0]) {
                    p = rotC(p);
                }
            } else if (v == p.right.key) {
                return p;
            } else if (v < p.right.key) {
                p.right.left = insertRec(p.right.left, v, grown);
                if (grown[0]) {
                    p = rotD(p);
                }
            } else {
                p.right.right = insertRec(p.right.right, v, grown);
                if (grown[0]) {
                    p = rotE(p);
                }
            }
        }
        return p;
    }
}
