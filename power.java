import java.util.*;
public class power{
    public static double pow(int  base , int exponent)
    {
        if(exponent==0)
            return 1;
        if(exponent==1)
            return base;
        int exp = exponent;
        if(exponent < 0)
            exp = -exp;
        double half = pow(base , exp/2);
        double ans ;
        if(exp%2==0)
        {
            ans= half * half;
        }
        else
        {
            ans= half * half * base;
        }
        if(exponent<0)
        {
            return 1 / ans;
        } 
        return ans;
    } 
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the base :");
       int base = sc.nextInt();
       System.out.print("Enter the Exponent:");
       int exponent = sc.nextInt();
       double res = pow(base , exponent);
       System.out.println(res);
    }
}