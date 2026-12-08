// Yusuf Enes Düz 240444043

class Student {

    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}

class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(Student s) {

        Node newNode = new Node(s);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public Student dequeue() {

        if (isEmpty()) {
            return null;
        }

        Student s = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return s;
    }

    public void display() {

        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}

class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;


    public void insertEnd(Student student) {

        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }


    public Student search(int studentId) {

        Node current = head;

        while (current != null) {

            if (current.data.studentId == studentId) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }


    public boolean updateGrade(int studentId, int newGrade) {

        Student s = search(studentId);

        if (s != null) {
            s.grade = newGrade;
            return true;
        }

        return false;
    }


    public boolean delete(int studentId) {

        Node current = head;

        while (current != null) {

            if (current.data.studentId == studentId) {

                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }

                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }

                return true;
            }

            current = current.next;
        }

        return false;
    }


    public void displayForward() {

        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }


    public void displayBackward() {

        Node current = tail;

        System.out.println("\nStudent Records (Backward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }


    public void selectionSort() {

        Node current = head;

        while (current != null) {

            Node min = current;
            Node temp = current.next;

            while (temp != null) {

                if (temp.data.grade < min.data.grade) {
                    min = temp;
                }

                temp = temp.next;
            }

            Student s = current.data;
            current.data = min.data;
            min.data = s;

            current = current.next;
        }
    }


    public void insertionSort() {

        Node current = head.next;

        while (current != null) {

            Node previous = current.prev;

            while (previous != null &&
                    previous.data.grade > current.data.grade) {

                Student temp = previous.data;
                previous.data = current.data;
                current.data = temp;

                previous = previous.prev;
            }

            current = current.next;
        }
    }
}

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();


        Student s1 = new Student(24444043, "Yusuf", 0);
        Student s2 = new Student(24444044, "Emre", 0);
        Student s3 = new Student(2444445, "Hasan", 0);
        Student s4 = new Student(240444054, "Fatih", 0);
        Student s5 = new Student(24444032, "Emir", 0);


        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);


        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);


        waitingQueue.display();


        System.out.println("\n--- Grading Assignments ---");

        Student student;

        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 80);
        System.out.println(student.name + " graded: " + student.grade);

        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 95);
        System.out.println(student.name + " graded: " + student.grade);

        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 65);
        System.out.println(student.name + " graded: " + student.grade);


        waitingQueue.display();


        System.out.println("\n--- Search Student ---");

        Student found = studentList.search(24444043);

        if (found != null) {
            System.out.println("Student found: " + found);
        }


        System.out.println("\n--- Delete Student ---");

        if (studentList.delete(24444044)) {
            System.out.println("Student 24444005 deleted successfully.");
        }


        studentList.displayForward();


        studentList.selectionSort();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.displayForward();


        studentList.insertionSort();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.displayForward();

    }
}

// QUESTIONS Selection Sort ______ in all cases.
//
//Answer: O(n²)
//
//Insertion Sort Best case: ______
//
//Answer: O(n)