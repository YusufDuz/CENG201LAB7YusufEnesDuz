// Yusuf Enes Düz 240444043


class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    public void enqueue(int value) {

        Node newNode = new Node(value);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public int dequeue() {

        if (isEmpty()) {
            return -1;
        }

        int value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return value;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}

public class ReverseQueueDemo {

    public static void reverseQueue(Queue queue1, Queue queue2) {

        if (queue1.isEmpty()) {
            return;
        }

        int value = queue1.dequeue();

        reverseQueue(queue1, queue2);

        queue2.enqueue(value);
    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}

// Question 1 == The queue would not be reversed. It would keep the original order
// Question 2 == O(n) because each element is processed once

