import java.util.HashSet;
public class HashSetEx {
    public static void main(String args[])
    {
        HashSet<String> cars = new HashSet<String>();
        cars.add("volvo");
        cars.add("BMW");
        cars.add("ford");
        cars.add("BMW");
        cars.add("Mazda");
        System.out.println(cars);

        //Check If elements is exist or not 
        //contains method
         cars.contains("Mazda");

        //remove method 
        cars.remove("volvo");

        //size method 
        cars.size();

        //clear method 
        cars.clear();

        //for each loop
        for(String i: cars)
        {
            System.out.println(i);
        }
    }
    
}
