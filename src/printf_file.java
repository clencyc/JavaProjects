public class printf_file {
    public static void main(String[] args) {
        // printf() = is a method used to format output
        // %[flags][width][.precision] -> [specifier-character]
        // flags

        String name = "Spongebob";
        char firstLetter = 'S';
        int age = 30;
        double height = 60.5;
        boolean isEmployed = true;
        double pric1 = 9.99;
        double pric2 = 100000.15;
        double pric3 = -54.01;

        System.out.printf("Hello %s\n", name);
        System.out.printf("Your name starts with a %c\n", firstLetter);
        System.out.printf("You ar %d years old\n", age);
        System.out.printf("YOu are %f inches tall\n", height);
        System.out.printf("Employed: %b\n", isEmployed);
        System.out.printf("%s is %d years old\n", name, age);

        System.out.printf("%+.2f\n", pric1);
        System.out.printf("%,.2f\n", pric2);
        System.out.printf("%.2f\n", pric3);
    }
}
