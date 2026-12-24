package SinglyLinkedList;

public class SinglyLinkedList<E> {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void addFirst(E element) {
        Node<E> newNode = new Node<>(element, head);
        head = newNode;
        if (isEmpty())
            tail = head;
        size++;
    }

    public E getFirst() {
        if (isEmpty()) return null;
        return head.getElement();
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E delete = head.getElement();
        head = head.getNext();
        size--;
        if (isEmpty())
            tail = null;
        return delete;
    }

    public void addLast(E element) {
        Node<E> newNode = new Node<>(element, null);
        if (isEmpty())
            head = newNode;
        else
            tail.setNext(newNode);
        tail = newNode;
        size++;
    }

    public E getLast() {
        if (isEmpty()) return null;
        return tail.getElement();
    }

    public E removeLast() {
        if (isEmpty()) return null;
        E delete = tail.getElement();
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            Node<E> temp = head;
            while (temp.getNext() != tail) {
                temp = temp.getNext();
            }
            temp.setNext(null);
            tail = temp;
        }
        size--;
        return delete;
    }

    public void display() {
        Node<E> temp = head;
        while (temp != null) {
            System.out.print(temp.getElement() + "-->");
            temp = temp.getNext();
        }
        System.out.println("null");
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
