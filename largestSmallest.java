import java.util.*;
public class largestSmallest
{
    public static void main(String[] args)
    {
        int len = args.length;
        for(int i =0;i<len;i++)
        {
            System.out.println(args[i]);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int size=sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("Enter the elements:");
        for(int i =0;i<size;i++)
        {
            list.add(i,sc.nextInt());
        }
        System.out.print("Array List: ");
        for(int i =0;i<size;i++)
        {
            System.out.print(list.get(i)+" ");
        }
        int largest = Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i =0;i<size;i++)
        {
            largest = Math.max(largest,list.get(i));
            smallest= Math.min(smallest,list.get(i));
        }
        System.out.println("\nLargest and Smallest Number in array are :" +largest +" "+ smallest);
    }
}