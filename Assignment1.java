package assignment_1;
import java.util.Arrays;

// Assignment 1 - Data Structure
// Name: Fatima Saeed
// Solved Questions: Odd Questions (1, 3, 5, 7, 9, 11, 13, 15)

public class Assignment1 {

    // Node for Singly and Circular Linked List
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    // Node for Doubly Linked List
    static class DNode {
        int data;
        DNode next, prev;

        DNode(int data) { this.data = data; }
    }

    // ================= Q1: Clone an array =================
    public static void q1() {
        int[] original = {10, 20, 30, 40, 50};
// Clone the original array
        int[] copy = original.clone();
        System.out.println("Q1 - Original: " + Arrays.toString(original));
        System.out.println("Q1 - Copy: " + Arrays.toString(copy));
    }

    // ================= Q3: Delete a specific element from array =================
    public static void q3() {
        int[] arr = {10, 20, 30, 40, 50};
        int valueToDelete = 30;
// New array smaller by 1 because we deleted one element;


        int[] result = new int[arr.length - 1];
        int index = 0;
// Copy all elements except the deleted one
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != valueToDelete) {
                result[index] = arr[i];
                index++;
            }
        }
        System.out.println("Q3 - After deleting " + valueToDelete + ": " + Arrays.toString(result));
    }

    // ================= Q5: Concatenate two linked lists =================
    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) return head2;
// Go to the last node of first list
        Node temp = head1;

        while (temp.next != null) temp = temp.next;
// Connect last node to head of second list
        temp.next = head2;
        return head1;
    }

    public static void q5() {
        Node list1 = new Node(1);
        list1.next = new Node(2);
        list1.next.next = new Node(3);
        Node list2 = new Node(4);
        list2.next = new Node(5);
        Node merged = concatenate(list1, list2);
        System.out.print("Q5 - Merged List: ");
        printSingly(merged);
    }

    // ================= Q7: Search in Singly Linked List =================
    public static int searchSingly(Node head, int key) {

        Node temp = head;
        int position = 1;
// Search node by node
        while (temp != null) {
            if (temp.data == key) return position;
            temp = temp.next;
            position++;
        }
        return -1; // Not found
    }

    public static void q7() {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        System.out.println("Q7 - Position of 20: " + searchSingly(head, 20));
        System.out.println("Q7 - Position of 99: " + searchSingly(head, 99));
    }

    // ================= Q9: Delete a specific value from Singly =================
    public static Node deleteValue(Node head, int value) {
        if (head == null) return null;
// If value is in first node, return second node
        if (head.data == value) return head.next;
        Node temp = head;
        while (temp.next != null) {
            if (temp.next.data == value) {
// Skip the deleted node
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    public static void q9() {
        Node head = new Node(10);
        head.next = new Node(20);

        head.next.next = new Node(30);
        head = deleteValue(head, 20);
        System.out.print("Q9 - After deleting 20: ");
        printSingly(head);
    }

    // ================= Q11: Print Doubly Linked List in reverse =================
    public static void q11() {
        DNode n1 = new DNode(10);
        DNode n2 = new DNode(20);
        DNode n3 = new DNode(30);
        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;
// Go to last node
        DNode temp = n1;
        while (temp.next != null) temp = temp.next;
// Print backward using prev
        System.out.print("Q11 - Reverse: ");
        while (temp != null) {
            System.out.print(temp.data + " <-> ");

            temp = temp.prev;
        }
        System.out.println("null");
    }

    // ================= Q13: Insert node at specific position in Circular =================
    public static Node insertCircular(Node head, int position, int value) {
        Node newNode = new Node(value);
        if (head == null) { newNode.next = newNode; return newNode; }
// Insert at first position
        if (position == 1) {
            Node last = head;
            while (last.next != head) last = last.next;
            newNode.next = head;
            last.next = newNode;
            return newNode;
        }
// Go to node before insertion position

        Node temp = head;
        for (int i = 1; i < position - 1; i++) temp = temp.next;
        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }

    public static void q13() {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = head;
        head = insertCircular(head, 2, 15);
        System.out.print("Q13 - After inserting 15 at position 2: ");
        Node temp = head;
        do { System.out.print(temp.data + " -> "); temp = temp.next; } while (temp != head);
        System.out.println("(back to head)");
    }


    // ================= Q15: Search in Circular Linked List =================
    public static boolean searchCircular(Node head, int key) {
        if (head == null) return false;
        Node temp = head;
// Search in full circle until back to head
        do {
            if (temp.data == key) return true;
            temp = temp.next;
        } while (temp != head);
        return false;
    }

    public static void q15() {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = head;
        System.out.println("Q15 - Found 20? " + searchCircular(head, 20));

        System.out.println("Q15 - Found 99? " + searchCircular(head, 99));
    }

    // Helper method to print Singly Linked List
    public static void printSingly(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Main method to run all questions
    public static void main(String[] args) {
        q1();
        q3();
        q5();
        q7();
        q9();

        q11();
        q13();
        q15();
    }
}
