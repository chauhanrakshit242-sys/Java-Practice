
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.*;
public class sieveprime {
     public static void main(String[] args) throws IOException
     {
        BufferedReader br  = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer str = new StringTokenizer(br.readLine());
        int value = Integer.parseInt(str.nextToken());
        // for for loop \
        for(int i = 2 ; i<= value ;i++)
        {
            boolean isprime=true;
            for(int j=2;j <= i/j ;j++)
            {
                if(j % i==0)
                {
                    isprime=false;
            }
            if(isprime)
            {
                System.out.println(i);
            }
        }
     }
}
