package miniprograms;


import java.sql.SQLOutput;
import java.util.Scanner;

public class weightconvert {
    public static void main(String[] args) {
        // weight conversion program

        // declare variables
        Scanner scanner = new Scanner(System.in);
        double weight;
        double newWeight;
        int choice;

        // welcome message
        System.out.println("Weight conversion program");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2. Convert kgs to lbs");

        // prompt for user choice
        System.out.println(" Choose an option: ");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.println("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.printf("The new weight in kgs is: %.2f ", newWeight);
        }
        else if(choice == 2) {
            System.out.println("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20468;
            System.out.printf("The new weight in lbs is: %.2f ", newWeight);
        }
        // invalid number
        else{
            System.out.println("That was not a valid choice");
        }
        scanner.close();
    }
}










