import java.util.*;
public class CollectionEx {
    public static void main(String args[])
    {
        ArrayList<Integer> number = new ArrayList<>();
        number.add(5);
        number.add(1);
        number.add(7);
        number.add(3);
        number.add(9);
        Collections.sort(number);
        System.out.println(number);

        //printreverse
        Collections.sort(number,Collections.reverseOrder());
        System.out.println(number);

        
    }
    
}
