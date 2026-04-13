package queue.implementation;

import java.util.Scanner;

public class CircularQueueArray
{
    private int[] arr;
    private int front;
    private int rear;
    private int capacity;

    //Constructor
    public CircularQueueArray(int size)
    {
        if (size < 2)
        {
            throw new IllegalArgumentException("Size must be at least 2 for circular queue.");
        }
        arr = new int[size+1];
        capacity = size;
        front = 0;
        rear = 0;
    }

    public boolean isEmpty()
    {
        return rear == front;
    }

    public boolean isFull()
    {
        return (rear + 1) % capacity == front;
    }


    void enqueue(int data)
    {
        if (isFull())
        {
            System.out.print("\nQueue is Full");
        }
        else
        {
            rear = (rear + 1) % capacity;
            arr[rear] = data;
        }
    }

    void dequeue()
    {
        if (isEmpty())
        {
            System.out.print("\nQueue is Empty");

        }
        else
        {
            front = (front + 1) % capacity;

        }
    }

    // Peek / Front element
    public int peek()
    {
        if (isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return arr[(front + 1) % capacity];
    }

    // Display queue
    public void display()
    {
        if (isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements (front → rear): ");

        int i = (front + 1) % capacity;

        while (true)
        {
            System.out.print(arr[i] + " ");

            if (i == rear) break;

            i = (i + 1) % capacity;
        }

        System.out.println();
    }

    // Menu-driven main
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter the size of queue : ");
        int size = sc.nextInt();
        CircularQueueArray queue = new CircularQueueArray(size);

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
                    queue.enqueue(data);
                }
                case 2 -> queue.dequeue();
                case 3 -> System.out.println("Front element: " + queue.peek());
                case 4 -> queue.display();
                case 5 -> exit = true;
                default -> System.out.println("Invalid choice");
            }
        }
        sc.close();
    }


}
