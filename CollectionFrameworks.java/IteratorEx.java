import java.util.ArrayList;
import java.util.Iterator;
public class IteratorEx {
    public static void main(String args[])
    {
        ArrayList<String> cars = new ArrayList<>();
        cars.add("volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        
        //get the iterator
        Iterator<String> it = cars.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
    }
    
}
