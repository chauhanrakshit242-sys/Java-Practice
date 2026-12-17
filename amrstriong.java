
import java.util.Scanner;

public class amrstriong {
    public static void main(String[] args) {
        
        Scanner sc = new  Scanner(System.in);
        int number = sc.nextInt();
        do{
        int ans =0 ;
        int a = number;
        while(a!=0)
        {
            int digit = a % 10;
            ans = ans +  digit* digit * digit;
            a = a/10;
        }
        if(ans == number)
        {
            System.out.println("Number is Armstrong");
        }
        else
        {
            System.out.println("Number is not Armstrong");
        }
       }
       while(number!=-1);
    }
}
