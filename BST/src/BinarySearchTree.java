import java.util.Random;
import java.util.Stack;

public class BinarySearchTree {
    private class Node{
        Node left;
        Node right;
        int key;

        public Node(int v) {
            key = v;
        }
    }
    record Wynik(Node p1, Node p2) {}

    private Node root;
    private static Random random = new Random();

    Wynik search(int v){
        Node p = root;
        Node last = null;
        while(p!=null && p.key!=v){
            last =p;
            if(p.key<v){
                p = p.right;
            }else{
                p = p.left;
            }
        }
        return new Wynik(p,last);
    }


    public Node insert(int v) {
        Wynik wynik = search(v);
        Node p = wynik.p1();
        Node last = wynik.p2();

        if (p != null) {
            return p;
        }

        Node pNew = new Node(v);
        if (last == null) {
            root = pNew;
        } else if (last.key > v) {
            last.left = pNew;
        } else {
            last.right = pNew;
        }

        return pNew;
    }

    public Node delete(int v) {
        Wynik wynik = search(v);
        Node p = wynik.p1();
        Node last = wynik.p2();

        if (p == null) {
            return null; // nie ma takiego elementu
        }

        // 1) oraz 2) brak dzieci LUB jedno dziecko
        if (p.left == null || p.right == null) {
            Node child = (p.left != null) ? p.left : p.right; // dla liścia będzie null

            if (last == null) {
                root = child;
            } else if (last.left == p) {
                last.left = child;
            } else {
                last.right = child;
            }
        }
        // 3) dwoje dzieci
        else {
            Node nParent = p;

            if (random.nextBoolean()) {
                // najmniejszy z prawego poddrzewa (następnik)
                Node n = p.right;
                while (n.left != null) {
                    nParent = n;
                    n = n.left;
                }

                p.key = n.key;

                if (nParent.left == n) {
                    nParent.left = n.right;
                } else {
                    nParent.right = n.right;
                }
            } else {
                // największy z lewego poddrzewa (poprzednik)
                Node n = p.left;
                while (n.right != null) {
                    nParent = n;
                    n = n.right;
                }

                p.key = n.key;

                if (nParent.right == n) {
                    nParent.right = n.left;
                } else {
                    nParent.left = n.left;
                }
            }
        }
        return p;
    }

    //nierekursywne wyswietlanie (preorder)
    void printNR(){
        Stack s = new Stack();
        s.push(root);
        while(!s.empty()){
            Node p= (Node) s.pop();
            System.out.println(p.key);
            if(p.right != null){
                s.push(p.right);
            }
            if(p.left!= null){
                s.push(p.left);
            }
        }
    }


}


