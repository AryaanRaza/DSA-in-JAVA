package queue;

import java.util.Scanner;

public class LinearQueueLinkedList
{
    public static class Node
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

    void transversal()
    {
        System.out.print("\nThe queue is as : ");
        Node temp = front;
        while (temp != null)
        {
            System.out.print(temp.data);
            temp = temp.next;
            System.out.print("->");
        }
        System.out.print("null\n");

    }

    void enQueue(int data)
    {
        Node newNode = new Node(data);
        if (newNode == null)
        {
            System.out.print("\nQueue is full");
        }
        else
        {
            if (front == null)
            {
                front = rear = newNode;
            }
            else
            {
                rear.next = newNode;
                rear = newNode;
            }

        }
    }

    void deQueue()
    {
        if(front == null){
            System.out.print("\nQueue is Empty");
        }else{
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

    // Menu-driven main
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
       // System.out.print("\nEnter the size of queue : ");
        //int size = sc.nextInt();
        LinearQueueLinkedList queue = new LinearQueueLinkedList();

        boolean exit = false;

        while (!exit)
        {
            System.out.println("\n1. Enqueue  2. Dequeue  3. Peek  4. Display  5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1 ->
                {
                    System.out.print("Enter element to insert: ");
                    int data = sc.nextInt();
                    queue.enQueue(data);
                }
                case 2 -> queue.deQueue();
                case 3 -> System.out.println("Front element: " + queue.peek());
                case 4 -> queue.transversal();
                case 5 -> exit = true;
                default -> System.out.println("Invalid choice");
            }
        }
        sc.close();
    }


}
