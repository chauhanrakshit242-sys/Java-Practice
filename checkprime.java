
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class checkprime {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int value = Integer.parseInt(br.readLine());

        boolean isprime = true;

        if (value <= 1) {
            isprime = false;
        }
        else {
            for (int i = 2; i <= value ; i++) {

                if (value % i == 0) {
                    isprime = false;
                    break;
                }
            }
        }

        if (isprime) {
            System.out.println(value + " is a Prime Number");
        }
        else {
            System.out.println(value + " is not a Prime Number");
        }
    }
}
