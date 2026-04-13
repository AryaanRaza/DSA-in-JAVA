package linkedlist.implementation;

import java.util.Scanner;

public class DoublyLinkedList
{
    private static class Node
    {
        Node prev;
        int data;
        Node next;

        Node(int data)
        {
            this.prev = null;
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size = 0;

    public void insertAtStart(int data)
    {
        Node newNode = new Node(data);
        newNode.next = head;
        if (head != null){
            head.prev = newNode;
        }
        head = newNode;
        size++;
    }

    public void insertAtIndex(int index, int data)
    {
        if (index < 1 || index > size + 1)
        {
            System.out.print("\nInvalid index , Enter value between 1 and " + (size + 1));
            return;
        }
        if (index == 1)
        {
            insertAtStart(data);
            return;
        }
        if (index == size + 1)
        {
            insertAtEnd(data);
            return;
        }
        int i = 1;
        Node curr = head;
        while (curr != null)
        {
            if (i + 1 == index)
            {
                Node newNode = new Node(data);
                newNode.prev = curr;
                newNode.next = curr.next;
                curr.next.prev = newNode;
                curr.next = newNode;
                size++;
                return;
            }
            curr = curr.next;
            i++;
        }

    }

    public void insertAtEnd(int data)
    {
        Node newNode = new Node(data);
        if (head == null)
        {
            head = newNode;
            size++;
            return;
        }
        Node temp = head;
        while (temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
        size++;
    }

    public void deleteAtStart()
    {
        if (head == null)
        {
            System.out.print("\nList is empty");
            return;
        }
        if (head.next == null)
        {
            head = null;
        }
        else
        {
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    public void deleteAtIndex(int index)
    {
        if (index < 1 || index > size)
        {
            System.out.print("\nInvalid index , Enter value between 1 and " + size);
            return;
        }

        if (index == 1)
        {
            deleteAtStart();
            return;
        }

        Node curr = head;
        int i = 1;

        while (curr != null)
        {
            if (i == index)
            {
                if (curr.next != null)
                {
                    curr.next.prev = curr.prev;
                }

                if (curr.prev != null)
                {
                    curr.prev.next = curr.next;
                }

                size--;
                return;
            }

            curr = curr.next;
            i++;
        }
    }


    public void deleteByValue(int value)
    {
        if (head == null)
        {
            System.out.print("\nList is empty");
            return;
        }

        if (head.data == value)
        {
            deleteAtStart();
            return;
        }

        Node curr = head;
        while (curr.next != null && curr.next.data != value)
        {
            curr = curr.next;
        }
        if (curr.next == null)
        {
            System.out.println("Value " + value + " not found in the list");
            return;
        }
        Node temp = curr.next.next;
        if (temp != null)
        {
            temp.prev = curr;
        }
        curr.next = temp;
    }

    public void deleteAtEnd()
    {
        if (head == null)
        {
            System.out.print("\nList is empty");
            return;
        }
        if (head.next == null)
        {
            head = null;
            size--;
            return;
        }
        Node curr = head;
        while (curr.next.next != null)
        {
            curr = curr.next;
        }
        curr.next = null;
        size--;
    }

    boolean search(int key)
    {
        Node curr = head;
        while (curr != null)
        {
            if (curr.data == key)
            {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public int getAtIndex(int index)
    {
        if (index < 1 || index > size)
        {
            System.out.println("Invalid index");
            return -1;
        }

        Node curr = head;
        int i = 1;

        while (curr != null)
        {
            if (i == index)
            {
                return curr.data;
            }

            curr = curr.next;
            i++;
        }

        return -1;
    }


    public void display()
    {
        Node temp = head;
        if (temp == null)
        {
            System.out.print("\nList is empty");
            return;
        }
        while (temp != null)
        {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }

        System.out.print("null");
    }


    //***********Reverse***********
    public void reverse()
    {
        Node curr = head;
        Node temp = null;

        while (curr != null)
        {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;
            curr = curr.prev;
        }

        if (temp != null)
        {
            head = temp.prev;
        }
    }


    public int getSize()
    {
        return size;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        DoublyLinkedList list = new DoublyLinkedList();

        boolean flag = true;
        while (flag)
        {
            System.out.print("\nEnter---\n   1 to insert\n   2 to Delete\n   3 to reverse list\n   4 to search \n   5 to get Size\n   6 to get value at index\n   7 to exit ");
            System.out.print("\n   Your choice : ");
            int choice = sc.nextInt();
            switch (choice)
            {
                case 1:
                    System.out.print("\nEnter---\n  1 at Start\n  2 to at End\n  3 to at index");
                    System.out.print("\n  Your choice : ");
                    int c1 = sc.nextInt();
                    System.out.print("\nEnter data : ");
                    int data = sc.nextInt();
                    switch (c1)
                    {
                        case 1:
                            list.insertAtStart(data);
                            break;

                        case 2:
                            list.insertAtEnd(data);
                            break;

                        case 3:
                            System.out.print("\nEnter index : ");
                            int index = sc.nextInt();
                            list.insertAtIndex(index, data);
                            break;
                    }
                    break;

                case 2:
                    System.out.print("\nEnter---\n  1 at Start\n  2 to at End\n  3 to at index\n  4 to at value");
                    System.out.print("\n  Your choice : ");
                    int c2 = sc.nextInt();
                    switch (c2)
                    {
                        case 1:
                            list.deleteAtStart();
                            break;

                        case 2:
                            list.deleteAtEnd();
                            break;

                        case 3:
                            System.out.print("\nEnter index : ");
                            int index = sc.nextInt();
                            list.deleteAtIndex(index);
                            break;
                        case 4:
                            System.out.print("\nEnter value : ");
                            int value = sc.nextInt();
                            list.deleteByValue(value);
                            break;
                    }
                    break;

                case 3:
                    list.reverse();
                    break;

                case 4:
                    System.out.print("\nEnter value to search: ");
                    int value = sc.nextInt();
                    if (list.search(value))
                    {
                        System.out.println("\nValue found");
                    }
                    else
                    {
                        System.out.println("\nValue not present");
                    }
                    break;

                case 5:
                    System.out.println("\nSize of Linked List : " + list.getSize());
                    break;

                case 6 :
                    System.out.print("\nEnter the index : ");
                    int index = sc.nextInt();
                    System.out.print("\nValue is : "+list.getAtIndex(index)+"\n");
                    break;

                case 7:
                    flag = false;
                    break;

                default:
                    System.out.print("\nWrong Entry try again");
            }
            list.display();
        }

    }

}
