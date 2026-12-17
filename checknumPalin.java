import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class checknumPalin
{
    public static int reverse(int val)
    {
        int ans =0;
         while(val!=0)
         {
            int digit = val % 10;
            ans = (ans * 10 ) + digit;
            val = val /10;
         }
         return ans;
    }
       public  static void main (String[] args) throws  IOException
       {
          BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
          StringTokenizer str = new StringTokenizer(br.readLine());
          int value = Integer.parseInt(str.nextToken());
          int res = reverse(value);
          if(value==res)
          {
            System.out.println("Number is Plaindrome");
          }
          else
          {
            System.out.println("Number is not Plaindrome Number");
          }
       }
}