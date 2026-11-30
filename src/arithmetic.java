public class arithmetic {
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

        System.out.println(Math.PI);
        System.out.println(Math.E);

        double result1;
        result1 = Math.pow(2, 3); //pow = power.
        result1 = Math.abs(-5);
        result1 = Math.sqrt(9);
        result1 = Math.round(3.13567);
        result1 = Math.ceil(3.14);
        result1 = Math.floor(3.99);
        result1 = Math.max(10, 20);
        result1 = Math.min(10, 20);

        System.out.println(result);

        System.out.println(m);
    }
}
