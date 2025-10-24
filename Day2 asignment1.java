
import java.util.Scanner;

class CircularLinkedList {

    Node head = null;
    Node tail = null;

    class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public void insertAtPosition(int data, int position) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            return;
        }

        if (position == 1) {
            newNode.next = head;
            head = newNode;
            tail.next = head;
            return;
        }

        Node temp = head;
        int count = 1;
        while (count < position - 1 && temp.next != head) {
            temp = temp.next;
            count++;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        if (temp == tail) {
            tail = newNode;
        }
        tail.next = head;
    }

    public void deleteByData(int data) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;
        Node previous = tail;
        boolean found = false;

        do {
            if (current.data == data) {
                found = true;
                if (current == head) {
                    head = head.next;
                    tail.next = head;
                } else if (current == tail) {
                    tail = previous;
                    tail.next = head;
                } else {
                    previous.next = current.next;
                }
                System.out.println("Node with data " + data + " deleted.");
                return;
            }
            previous = current;
            current = current.next;
        } while (current != head);

        if (!found) {
            System.out.println("Node with data " + data + " not found.");
        }
    }

    public void modifyNode(int oldData, int newData) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;
        boolean found = false;

        do {
            if (temp.data == oldData) {
                temp.data = newData;
                System.out.println("Node data updated from " + oldData + " to " + newData);
                found = true;
                break;
            }
            temp = temp.next;
        } while (temp != head);

        if (!found) {
            System.out.println("Node with data " + oldData + " not found.");
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;
        System.out.print("Circular Linked List: ");
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(Back to Head: " + head.data + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CircularLinkedList list = new CircularLinkedList();
        int choice;

        do {
            System.out.println("\n--- Circular Linked List Menu ---");
            System.out.println("1. Insert Node at Position");
            System.out.println("2. Delete Node by Data");
            System.out.println("3. Modify Node Data");
            System.out.println("4. Display List");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter data: ");
                    int data = sc.nextInt();
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();
                    list.insertAtPosition(data, pos);
                    break;

                case 2:
                    System.out.print("Enter data to delete: ");
                    int delData = sc.nextInt();
                    list.deleteByData(delData);
                    break;

                case 3:
                    System.out.print("Enter old data: ");
                    int oldData = sc.nextInt();
                    System.out.print("Enter new data: ");
                    int newData = sc.nextInt();
                    list.modifyNode(oldData, newData);
                    break;

                case 4:
                    list.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
