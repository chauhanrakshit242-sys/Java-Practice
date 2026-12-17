import java.util.*;
public class reverse
{
    public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);
         String value = sc.nextLine();
         int val = Integer.parseInt(value);
         int ans =0;
         while(val!=0)
         {
            int digit = val % 10;
            if((ans > Integer.MAX_VALUE / 10)|| (ans == Integer.MAX_VALUE/10 && digit > 7 ) ||(ans < Integer.MIN_VALUE /10 ) || (ans == Integer.MIN_VALUE/10 && digit < -8))
            {
                System.out.println("Integer Overflow");
                return;
            }
            ans = (ans * 10 ) + digit;
            val = val /10;
         }
         System.out.println("Reverse value for " + ans);
    }
}