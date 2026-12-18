class NodeList {
    static class Item {
        NodeAvl node;
        Item next;

        Item(NodeAvl node) {
            this.node = node;
        }
    }

    Item head;
    Item tail;
    int size;

    void add(NodeAvl node) {
        Item item = new Item(node);
        if (head == null) {
            head = tail = item;
        } else {
            tail.next = item;
            tail = item;
        }
        size++;
    }

    boolean isEmpty() {
        return size == 0;
    }
}