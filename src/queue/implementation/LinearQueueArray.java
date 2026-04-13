package queue.implementation;

import java.util.Scanner;

public class LinearQueueArray
{
    private int[] arr;
    private int front;
    private int rear;
    private int capacity;

    //Constructor
    public LinearQueueArray(int size)
    {
        arr = new int[size];
        capacity = size;
        front = -1;
        rear = -1;
    }

    // Check if queue is empty
    public boolean isEmpty()
    {
        return rear == front && front == -1;
    }

    // Check if queue is full
    public boolean isFull()
    {
        return rear == capacity - 1;
    }

    // Enqueue operation
    void enqueue(int data)
    {
        if (isFull())
        {
            System.out.print("\nThe Queue is full");
        }
        else
        {
            arr[++rear] = data;
            System.out.print("\nEnqueued element : " + data);
        }
    }

    // Dequeue operation
    int dequeue()
    {
        if (isEmpty())
        {
            System.out.print("\nQueue is empty");
            return -1;
        }
        else
        {
            return arr[++front];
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

        return arr[front];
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
        for (int i = front; i <= rear; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Menu-driven main
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter the size of queue : ");
        int size = sc.nextInt();
        LinearQueueArray queue = new LinearQueueArray(size);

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



