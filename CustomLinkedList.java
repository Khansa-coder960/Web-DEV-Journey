import java.util.*;
class Node{
    int data ;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class CustomLinkedList {
    Node head;
    void insertAtBeg(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
    void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void delAtBeg(){
        if(head == null){
            System.out.println("Empty List");
return;
        }
        head = head.next;

    }
    void delAtPos(int key){
        if(head == null){
            System.out.println("Empty List");
            return;
        }
        if(head.data == key){
            head = head.next;
            return;
        }
        Node temp = head;
        while(temp != null && temp.data != key){
            temp = temp.next;
        }
        if(temp == null){
            System.out.println("Key not found");
            return;
        }
        else{
            temp = temp.next;
        }
    }
    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    Boolean search(int key){
        Node temp = head;
        while(temp != null){
            if(temp.data == key)
                return true;
            temp = temp.next;
            }
        return false;
    }
   void sort(){
    Node end = null;
    while(end !=  head){
        Node temp = head;
        while(temp.next != end){
            if(temp.data > temp.next.data){
                int t = temp.data;
                temp.data = temp.next.data;
                temp.next.data = t;
            }
            temp = temp.next;
        }
        end = temp;
    }
   }
   void insertAtPos(int data,int pos){
    Node newNode = new Node(data);
    if(pos == 1){
        newNode.next = head;
        head = newNode;
        return;
    }
    Node temp  = head;
    for(int i = 1 ; temp!= null && i <pos-1 ; i++){
        temp = temp.next;
    }
    if(temp == null){
        System.out.println("Position not found");
        return;
    }
    newNode.next = temp.next;
    temp.next = newNode;
   }
      void reverse(){
    Node prev = null, current = head, next = null;
    while(current != null){
        next = current.next;
        current.next = prev;
        prev = current;
        current = next;
    }
    head = prev;
      }  
        
    public static void main(String[] args){
        List list = new List();
        Scanner in = new Scanner(System.in);
        while(true){
        System.out.println("1 for Insertion At Beginning");
        System.out.println("2 for Insertion At End");
        System.out.println("3 for insertion at specific position");
        System.out.println("4 for Deletion At Beginning");
        System.out.println("5 for Deletion At Position");
        System.out.println("6 for Display");
        System.out.println("7 for Searching");
        System.out.println("8 for Sorting");
        System.out.println("9 for reverse");
        System.out.println("10 for Exit");
        System.out.println("Enter your choice:");
        int choice = in.nextInt();
        if(choice == 1){
            System.out.println("Enter data to insert at beginning:");
            int data = in.nextInt();
        list.insertAtBeg(data);
        }
        else if(choice == 2){
            System.out.println("Enter data to insert at end:");
            int data = in.nextInt();
        list.insertAtEnd(data);
    
                }
                else if(choice == 3){
                    System.out.println("Enter data to insert");
                    int data = in.nextInt();
                    System.out.println("Enter position");
                    int pos = in.nextInt();
                    list.insertAtPos(data,pos);
                }
                else if(choice == 4){
                    list.delAtBeg();
                }
                else if(choice == 5){
                    System.out.println("Enter key to delete:");
                    int key = in.nextInt();
                    list.delAtPos(key);
                }
        else if(choice == 6){
        list.display();
    }
        else if(choice == 10){
            System.out.println("Exiting...");
            System.exit(0);
        }
        else if(choice == 7){
            System.out.println("Enter element to search:");
            int key = in.nextInt();
            if(list.search(key)){
                System.out.println("Element is found");
            }else{
                System.out.println("Element not found");
            }
            }
            else if(choice == 8){
                list.sort();
            }
            else if(choice == 9){
                list.reverse();
            }
            else{
            System.out.println("invalid choice");
            }
        }
    }
}

