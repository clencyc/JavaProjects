public class datatypes {
    public static void main(String[] args) {
        int age = 30;
        int year = 2025;
        int quantity = 1;

        double price = 1345.99;
        double gpa = 3.5;
        double temperature = -12.5;

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        boolean isStudent = true;
        boolean forSale = true;
        boolean isOnline = true;

        // strings are a series of characters. They may have different reference types
        String name = "Clency Christine";
        String food = "pizza";
        String email = "fakeemail@gmail.com";
        String car = "BMW";

        System.out.println(age);
        System.out.println("The year is " + year);
        System.out.println(quantity);

        System.out.println(price);
        System.out.println(symbol);


        // System.out.println(isStudent);
        if (isStudent) {
            System.out.println("You are a student!");
        } else {
            System.out.println("You are NOT a student!");
        }

        System.out.println("Hello " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your gpa is: " + gpa);
        System.out.println("Your average letter grade is" + grade);
        System.out.println("Your email is " + email);

        System.out.println("The price is: " + currency + price);

        if (forSale) {
            System.out.println("There is a " + car + " for sale");
        } else {
            System.out.println("The " + car + " is not for sale");
        }
    }
}

