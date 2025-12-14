import java.util.ArrayList;
public class ArraylistEx {
    public static void main(String args[])
    {
        //add method
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
       System.out.println(cars);
        
        cars.add(0, "Mazda");
        
        //get Method
       cars.get(0);//get the first Element
       
       //set Method
       cars.set(0,"Opel");

       //remove Method
       cars.remove(0);

       //clear Method
       cars.clear();

       //size Method
       cars.size();

       //for each loop
       for(String i: cars)
       {
        System.out.println(i);
       }  
 }
}

