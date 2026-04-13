package queue.implementation;

import java.util.Scanner;

public class LinearQueueLinkedList
{
    //Node class
    static class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }

    private Node front = null;
    private Node rear = null;

    // Display the queue
    void display()
    {
        if (front == null)
        {
            System.out.print("\nQueue is empty");
            return;
        }
        System.out.print("\nQueue : ");
        Node temp = front;
        while (temp != null)
        {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null\n");

    }

    // Enqueue (Insert at rear)
    void enQueue(int data)
    {
        Node newNode = new Node(data);
        if (front == null)
        {
            // Queue is empty
            front = rear = newNode;
        }
        else
        {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Dequeue (Remove from front)
    void deQueue()
    {
        if (front == null)
        {
            System.out.print("\nQueue is Empty! Cannot dequeue");
            return;
        }
        else
        {
            front = front.next;
        }
    }

    // Peek / Front element
    public int peek()
    {
        if (front == null)
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return front.data;
    }

    // Check if queue is empty
    public boolean isEmpty()
    {
        return front == null;
    }

    // Menu-driven main
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        LinearQueueLinkedList queue = new LinearQueueLinkedList();
        System.out.println("=== Linked List Based Linear Queue ===\n");
        boolean exit = false;

        while (!exit)
        {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1 ->
                {
                    System.out.print("Enter element to enqueue: ");
                    int data = sc.nextInt();
                    queue.enQueue(data);
                }
                case 2 -> queue.deQueue();
                case 3 -> System.out.println("Front element: " + queue.peek());
                case 4 -> queue.display();
                case 5 -> exit = true;
                default -> System.out.println("Invalid choice");
            }
        }
        sc.close();
    }


}
