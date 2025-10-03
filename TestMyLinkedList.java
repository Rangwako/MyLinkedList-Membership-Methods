
public class TestMyLinkedList {
    public static void main(String[] args){
        MyLinkedList<Integer> list1 = new MyLinkedList<Integer>();
        MyLinkedList<Integer> list2 = new MyLinkedList<Integer>();
        MyLinkedList<Integer> list3 = new MyLinkedList<Integer>();
        
        
        list1.append(new Integer(2));
        list1.append(new Integer(3));
        list1.append(new Integer(4));
        
      
        list2.append(new Integer(3));
        list2.append(new Integer(12));
        list2.append(new Integer(21));
        
        list3 = list2.isMissing(list1);
        System.out.println("Element missing : "+list3);
        
        System.out.println("Member :"+list1.isMember(new Integer(1)));
                
        
    }
}
