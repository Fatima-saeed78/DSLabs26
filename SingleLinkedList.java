package package SingleLinkedList;

public class singleLinkedList<E> {
    private Node head = null;
    private Node tail = null;
    private int size = 0;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(E data) {
        Node newNode = new Node(data, head);
        head = newNode;
        if (size == 0)
            tail = head;
        size++;
    }

    public void addLast(E data) {
        Node newNode = new Node(data, null);
        if (isEmpty()) {
            head = newNode;
        } else {
            tail.setNext(newNode);
        }
        tail = newNode;
        size++;
    }

    public E getFirst() {
        if (isEmpty()) return null;
        return head.getData();
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E deleted = head.getData();
        head = head.getNext();
        size--;
        if (isEmpty())
            tail = null;
        return deleted;
    }

    public E getLast() {
        if (isEmpty()) return null;
        return tail.getData();
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.getData() + " -> ");
            current = current.getNext();
        }
        System.out.println("null");
    }

    class Node {
        private E data;
        private Node next;

        public Node(E data, Node next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
    }
};

public class singleLinkedList<E> {
    private Node head = null;
    private Node tail = null;
    private int size = 0;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(E data) {
        Node newNode = new Node(data, head);
        head = newNode;
        if (size == 0)
            tail = head;
        size++;
    }

    public void addLast(E data) {
        Node newNode = new Node(data, null);
        if (isEmpty()) {
            head = newNode;
        } else {
            tail.setNext(newNode);
        }
        tail = newNode;
        size++;
    }

    public E getFirst() {
        if (isEmpty()) return null;
        return head.getData();
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E deleted = head.getData();
        head = head.getNext();
        size--;
        if (isEmpty())
            tail = null;
        return deleted;
    }

    public E getLast() {
        if (isEmpty()) return null;
        return tail.getData();
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.getData() + " -> ");
            current = current.getNext();
        }
        System.out.println("null");
    }

    class Node {
        private E data;
        private Node next;

        public Node(E data, Node next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
    }
}
