class NodeQueue {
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

    void enqueue(NodeAvl node) {
        Item item = new Item(node);
        if (tail == null) {
            head = tail = item;
        } else {
            tail.next = item;
            tail = item;
        }
        size++;
    }

    NodeAvl dequeue() {
        NodeAvl node = head.node;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return node;
    }

    boolean isEmpty() {
        return size == 0;
    }
}