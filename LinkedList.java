import java.util.Scanner;

class Linkedlist{
    class GetNode{
        int data;
        GetNode next;
         }
         GetNode head=null;
         Scanner  sc = new Scanner(System.in);
         
         public void append(){
             GetNode newNode = new GetNode();
             int data=sc.nextInt();
             newNode.next=null;
             newNode.data=data;
             if(head==null){
                 head=newNode;
             }
             else{
                 GetNode ptr = head;
                 while (ptr.next!=null){
                     ptr=ptr.next;
                 }
                 ptr.next=newNode;
             }System.out.println(data+" is added ");
         }
         public void traverse(){
             if (head==null){
                 System.out.println("List is empty.");
             }
             else{
                 GetNode ptr = head;
                 System.out.println();
                 while(ptr!=null){
                     System.out.print(ptr.data+"->");
                     ptr=ptr.next;
                 }
                 System.out.print("NULL");
             }}
        public void add_at_beg(){
                GetNode newNode = new GetNode();
                int data=sc.nextInt();
                newNode.next=head;
                newNode.data=data;
                head=newNode;
                System.out.println(data+" is added ");
             }
        public void add_at_loc(){
            System.out.println("Enter the loaction:");
            int loc = sc.nextInt();
            GetNode ptr=head;
            GetNode newNode = new GetNode();
                int data=sc.nextInt();
                while((loc-2)!=0){
                ptr=ptr.next;loc=loc-1;
            }
                newNode.next=ptr.next;
                newNode.data=data;
                ptr.next=newNode;
                System.out.println(data+" is added ");
        }
         
    public static void main(String args[]){
        Linkedlist obj = new Linkedlist();
        Scanner sc = new Scanner (System.in);
        while(true){
        System.out.println();
        System.out.println("1. Append");
        System.out.println("2. Traverse");
        System.out.println("3. Add at the start");
        System.out.println("4. Add at the location");
        System.out.println("3. Delete at the start");
        System.out.println("0. EXIT");
        int ch=sc.nextInt();
        switch(ch){
            case 1:obj.append();break;
            case 2:obj.traverse();break;
            case 3:obj.add_at_beg();break;
            case 4:obj.add_at_loc();break;
            case 0:System.exit(0);
        }
    }
    }
}
