class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;

 
    void insert(int data) {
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

    
    void delete(int key) {
        Node temp = head, prev = null;

        
        if (temp != null && temp.data == key) {
            head = temp.next;
            return;
        }

       
        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }

      
        if (temp == null) {
            System.out.println("Element not found");
            return;
        }

        
        prev.next = temp.next;
    }

 
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class Main
 {
    public static void main(String[] args)
	{
        SinglyLinkedList list = new SinglyLinkedList();

    
        int[] elements = {25, 32, 45, 6, 24, 52};
        for (int el : elements) {
            list.insert(el);
        }

        System.out.println("Original List:");
        list.display();

      
        int deleteElement = 6;
        list.delete(deleteElement);

        System.out.println("After Deleting " + deleteElement + ":");
        list.display();
    }
}