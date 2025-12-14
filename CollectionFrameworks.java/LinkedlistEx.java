import java.util.LinkedList;
public class LinkedlistEx {
    public static void main(String args[])
    {
        LinkedList<String> list = new LinkedList<String>();
        list.addFirst("name");
        list.addFirst("My");
        list.add(2, "is");
        list.addLast("Saloni");
        System.out.println(list);

        //get Mehtod
        list.get(0);
        list.getLast();

        //size Method
        list.size();

        //remove method
       list.removeFirst();
       list.removeLast();
    }
    
}
