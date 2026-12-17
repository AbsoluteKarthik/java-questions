
import java.util.Scanner;

public class Palindrome {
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

        Node left = head;
        Node right = tail;

        boolean isPalindrome = true;

        while (left != null && right != null
                && left != right && left.prev != right) {

            if (left.data != right.data) {
                isPalindrome = false;
                break;
            }

            left = left.next;
            right = right.prev;
        }

        System.out.println(isPalindrome ? "Yes" : "No");

        sc.close();
    }
}
