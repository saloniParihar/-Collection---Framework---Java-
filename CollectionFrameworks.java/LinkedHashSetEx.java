import java.util.LinkedHashSet;
import java.util.TreeSet;
public class LinkedHashSetEx {
    public static void main(String args[])
    {
        LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
        set.add(11);
        set.add(22);
        set.add(33);
        set.add(44);
        set.add(55);
        System.out.println(set);

        //contains method 
        System.out.println(set.contains(55));

        //size method
        System.out.println(set.size());

        //for each loop
        for(int i:set)
        {
            System.out.println(i);
        }

        //remove method 
        set.remove(55);

        //clear
        //set.clear();
    }
    
    }

    

