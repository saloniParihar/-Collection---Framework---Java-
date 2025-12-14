import java.util.LinkedHashMap;
public class LinkedHashMapEx {
    public static void main(String args[])
    {
     LinkedHashMap<String, String> capitalCities = new LinkedHashMap <>();
        capitalCities.put("Englalnd", "London");
         capitalCities.put("India", "NewDelhi");
         capitalCities.put("Australia", "Wein");
         capitalCities.put("Norway", "Oslo");
         capitalCities.put("Norway", "Oslo");
         capitalCities.put("USA", "Washington");
         System.out.println(capitalCities);

         //get method
         capitalCities.get("England");

         //size method 
         capitalCities.size();

         //remove method
         capitalCities.remove("England");

         //for each loop
         //print keys
         for(String i:capitalCities.keySet())
         {
            System.out.println(i);
         }

         //print values
         for(String i : capitalCities.values())
         {
            System.out.println(i);
         }

    }
    
}
