import java.util.*;
public class gcd
{
    public static int gc_d(int a  , int b)
    {
        if(b==0) return a;
        return gc_d(b , a%b);
    }
    // for loop gcd finding 
    public static int gcd_for(int a , int b)
    {
        int ans =1;
        for(int i=2 ;i< Math.min(a,b);i++)
        {
            if(a %i ==0 && b%i==0)
            {
                ans =i;
            }
        }
        return ans;
    }
    public static void main(String[] args  )
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int ans= gc_d(a ,b);
        int res = gcd_for(a,b);
        System.out.println(ans);
        System.out.println(res);
    }   
}