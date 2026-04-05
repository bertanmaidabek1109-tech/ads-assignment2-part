class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedList {
    Node head;

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.addFirst(3);
        list.addFirst(1);
        list.addLast(5);
        list.addLast(2);

        list.printList();

        list.insertAt(2, 10);
        list.printList();

        list.removeLast();
        list.printList();

        list.removeByValue(10);
        list.printList();

        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.addLast(100);
        list2.addLast(200);

        list.combine(list2);
        list.printList();

        list.reverse();
        list.printList();
    }




    // 10. Sort list (Insertion Sort)
    public void sort() {
        Node sorted = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;

            sorted = insertSorted(sorted, current);
            current = next;
        }

        head = sorted;
    }

    private Node insertSorted(Node sorted, Node newNode) {
        if (sorted == null || newNode.data < sorted.data) {
            newNode.next = sorted;
            return newNode;
        }

        Node temp = sorted;
        while (temp.next != null && temp.next.data < newNode.data) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        return sorted;
    }

    // 9. Reverse list
    public void reverse() {
        Node prev = null;
        Node current = head;
        Node next;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        head = prev;
    }

    // 8. Combine two lists
    public void combine(SinglyLinkedList other) {
        if (head == null) {
            head = other.head;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = other.head;
    }

    // 6. Insert at position (0-based)
    public void insertAt(int index, int data) {
        if (index == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            if (temp == null) return;
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // 7. Remove by value
    public void removeByValue(int value) {
        if (head == null) return;

        if (head.data == value) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    // 2. Add to end
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // 1. Add to beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // 3. Remove last element
    public void removeLast() {
        if (head == null) return;

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    // 4. Print list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // 5. Search element
    public boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) return true;
            temp = temp.next;
        }
        return false;
    }

}