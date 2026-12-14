
import java.util.Scanner;

public class Delete {

    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int key = sc.nextInt();

        Node current = head;

        while (current != null) {
            if (current.data == key) {

                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }

                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;
                }
            }

            current = current.next;
        }

        if (head == null) {
            System.out.println("Empty");
        } else {
            current = head;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }

            System.out.println();

            current = tail;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.prev;
            }
        }

        sc.close();
    }
}
