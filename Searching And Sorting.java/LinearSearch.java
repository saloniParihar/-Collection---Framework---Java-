import java.util.Scanner;
public class LinearSearch {
    
      public  void display(int arr[], int n,  int key)
    {
        
         int flag = 0; 
         int pos = 0;
        for(int  i = 0; i< n; i++)
        {
            if(arr[i] == key)
            {
                flag = 1;
                pos = i;
                break; 
            }
        }
            if(flag == 0)
            {
                System.out.println("Element  is not found:");
            }
            else
                {
                    System.out.println( "element is found at the position:"+ pos);
                }
        
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = {6,4,3,2,1};
        int n= arr.length;
        int key; 
        System.out.println("Enter the element to be search:");
        key = sc.nextInt();
        LinearSearch obj = new LinearSearch();
        obj.display(arr , n, key);

    }
    
}
