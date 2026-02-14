package list;

class Node{
    int val;
    Node(int val){
        this.val = val;
    }

    Node next;

}

class LinkedList{
    private Node head;
    public boolean add(int val){
        if(this.head == null){
            this.head = new Node(val);
        }else{
            Node temp = new Node(val);
            temp.next = this.head;
            this.head = temp;
        }

        return true;
    }


    public void print(){
        Node temp = this.head;
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
    }
}

public class LinkedListBasic {


    public static void main(String[] args) {

        LinkedList list = new LinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.print();




    }



}
