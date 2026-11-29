import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // arithmetic
        int x = 10;
        int y = 2;
        int z;

        // z = x + y;
        // z = x - y;
        // z = x / y;
        // z = x % y; <- Modulus operator
        z = x * y;

        // AUGMENTED ASSIGNMENT OPERATORS
        int a = 10;
        int b = 3;
        a += b;
        a -= b;
        a *= b;
        a /= b;
        a %= b;


        //INCREAMENT AND DECREMENT OPERATIONS
        int m = 1;
        m++;
        m--;

        //ORDER OF OPERATIONS
        double result = 3 + 4 * (7 - 5) / 2.0;

        System.out.println(result);

        System.out.println(m);
    }
}



