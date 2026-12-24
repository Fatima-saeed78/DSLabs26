package CirucleLinkedList;

public class CircularLinkedList<E> {
    private Node<E> tail;
    private int size;

    public CircularLinkedList() {
        tail = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void addFirst(E element) {
        if (isEmpty()) {
            Node<E> newNode = new Node<>(element, null);
            tail = newNode;
            newNode.setNext(tail);
        } else {
            Node<E> newNode = new Node<>(element, tail.getNext());
            tail.setNext(newNode);
        }
        size++;
    }

    public void addLast(E element) {
        addFirst(element);
        tail = tail.getNext();
    }

    public void rotate() {
        if (tail != null)
            tail = tail.getNext();
    }

    public E getFirst() {
        if (isEmpty()) return null;
        return tail.getNext().getElement();
    }

    public E getLast() {
        if (isEmpty()) return null;
        return tail.getElement();
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E delete = tail.getNext().getElement();
        if (tail == tail.getNext())
            tail = null;
        else {
            tail.setNext(tail.getNext().getNext());
        }
        size--;
        return delete;
    }

    public E removeLast() {
        if (isEmpty()) return null;
        E delete = tail.getElement();
        if (tail == tail.getNext())
            tail = null;
        else {
            Node<E> temp = tail.getNext();
            while (temp.getNext() != tail) {
                temp = temp.getNext();
            }
            temp.setNext(tail.getNext());
            tail = temp;
        }
        size--;
        return delete;
    }

    public void display() {
        if (isEmpty()) return;
        Node<E> temp = tail.getNext();
        do {
            System.out.print(temp.getElement() + "-->");
            temp = temp.getNext();
        } while (temp != tail.getNext());
        System.out.println("go first(" + temp.getElement() + ")");
    }

    private static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E element, Node<E> next) {
            this.element = element;
            this.next = next;
        }

        public E getElement() {
            return element;
        }

        public void setElement(E element) {
            this.element = element;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
        
    }
}
