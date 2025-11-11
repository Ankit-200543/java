class Node{
    int data;
    Node Next;
    public Node(int d){
        this.data=d;
        this.Next=null;
    }
}
class linkedListStack{
    static Node head=null;
    public static void pushIntoStack(int d){
        if(head==null){
            Node temp=new Node(d);
            head=temp;
            
        }else{
           Node temp=new Node(d);
           temp.Next=head;
           head=temp;

        }
    }
    public static void Print(){
        if(head==null){
            System.out.println("Stack is Empty");
           
    }else{
        Node temp=head;
        while(temp!=null){
            if(head==temp){
                        System.out.println("top =>"+temp.data);
                        System.out.println("      ──");
            }
            else{
                System.out.println("      "+temp.data);
                System.out.println("      ──");
            }
       
        temp=temp.Next;
        }
    }
}
public static void pop(){
     if(head==null){
            System.out.println("Stack is Empty");     
    }else{
        System.out.println("The element "+head.data+" is removed");
        head=head.Next;
    }
}
public static void peek(){
      if(head==null){
            System.out.println("Stack is Empty");     
    }else{
        System.out.println("The Element "+head.data+ " is on Top of the stack");
    }
}
    public static void main(String args[]){
      pushIntoStack(10);
      pushIntoStack(20);
      peek();
    
    }

}