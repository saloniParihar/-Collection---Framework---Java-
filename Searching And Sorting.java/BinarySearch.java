
public class BinarySearch {
    public void display(int arr[] , int  key)
    {
       public  int i;
       public  int j = arr.length-1;
        int  flag = 0; 
        int pos = 0; 
        while(i<=j)
        {
        int mid =(i+j)/2;
        if(arr[mid] == key)
        {
            flag = 1;
            pos = i+1;
            break;
        }
        if(arr[mid]>key)
        {
            j = mid-1;
        }
        if(arr[mid]<key)
        {
            i = mid +1;
        }
    }
    }
    public static void main(String args[])
    {
        int arr[] = {4, 5, 6, 7, 1};
        

    }
    
}
