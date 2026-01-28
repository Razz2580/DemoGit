import java.util.Arrays;

class Node{
     int data;
     Node next;

    public Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class LinkedList {
    Node head;

    public void insertFirst(int data){
        Node newNode = new Node(data);
        newNode.next=head;
        head=newNode;
    }

    public void insertLast(int data){
        Node newNode= new Node(data);
        if(head==null){
            head=newNode;
        }

        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
    }

     public void deleteByValue(int value){
        if(head==null){
            return;
        }
        if(head.data==value){
            head=head.next;
            return;
        }

        Node temp=head;
        while(temp.next!=null){
            if(temp.next.data==value){
                temp.next=temp.next.next;
                return;
            }
            temp=temp.next;
        }

     }

     public void printList(){
        Node temp= head;
        while(temp!=null){
            System.out.print(temp.data + "->");
            temp=temp.next;
        }
         System.out.println("null");
     }

    public boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) return true;
            temp = temp.next;
        }
        return false;
    }

    public static void main(String[] args) {
        LinkedList list= new LinkedList();
        list.insertFirst(34);
        list.insertFirst(21);
        list.insertFirst(55);
        list.insertLast(1);
        list.insertLast(75);
        list.deleteByValue(1);

        list.search(2);

    }

}
