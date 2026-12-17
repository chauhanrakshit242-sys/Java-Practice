
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class sieveprime {

    // Method 1: Normal prime checking
    public static void forlopprime(int number) {

        for (int i = 2; i <= number; i++) {

            boolean isprime = true;

            for (int j = 2; j <= i / j; j++) {

                if (i % j == 0) {
                    isprime = false;
                    break;
                }
            }

            if (isprime) {
                System.out.print(i + " ");
            }
        }
    }

    // Method 2: Sieve of Eratosthenes
    public static void sieveMethod(int value) {

        if (value < 2) {
            return;
        }

        boolean[] isprime = new boolean[value + 1];

        Arrays.fill(isprime, true);

        isprime[0] = false;
        isprime[1] = false;

        for (int i = 2; i <= value / i; i++) {

            if (isprime[i]) {

                for (int j = i * i; j <= value; j += i) {
                    isprime[j] = false;
                }
            }
        }

        for (int i = 2; i <= value; i++) {

            if (isprime[i]) {
                System.out.print(i + " ");
            }
        }
    }
    // Range 
    public static void sieveRange(int start , int right)
    {
        if (right < 2) {
            return;
        }

        boolean[] isprime = new boolean[right + 1];

        Arrays.fill(isprime, true);

        isprime[0] = false;
        isprime[1] = false;

        for (int i = 2; i <= right / i; i++) {

            if (isprime[i]) {

                for (int j = i * i; j <= right; j += i) {
                    isprime[j] = false;
                }
            }
        }

        for (int i = start; i <= right; i++) {

            if (isprime[i]) {
                System.out.print(i + " ");
            }
        }
    }
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        System.out.print("Enter the Number: ");

        StringTokenizer st = new StringTokenizer(br.readLine());

     int start = Integer.parseInt(st.nextToken());
     int end = Integer.parseInt(st.nextToken());
      int value = Integer.parseInt(st.nextToken());
        System.out.println("\nPrime Numbers using Normal Method:");
        forlopprime(value);

        System.out.println("\n\nPrime Numbers using Sieve Method:");
        sieveMethod(value);

        System.out.println("\nPrime Number by range Query :");
        sieveRange(10 ,30);
        System.out.println();
    }
}
