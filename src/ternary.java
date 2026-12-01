import java.sql.SQLOutput;

public class ternary {
    public static void main(String[] args) {
        // use of ternary operator ? = Return 1 of 2 values if a condition is true
        // variable = (condition) ? ifTrue : ifFalse
        int score = 7;
//        if(score >= 60) {
//            System.out.println("PASS");
//        }
//        else{
//            System.out.println("FAIL");
//        }
        int number = 3;
        int hours = 13;
        int income = 6000;
        String evenOrodd = (number % 2 == 0) ? "EVEN" : "ODD";
        String timeOfDay = (hours < 12) ? "AM" : "PM";
        System.out.println(evenOrodd);
        System.out.println(timeOfDay);

        // tax brackets
        double taxRate = (income >= 40000) ? 0.25 : 0.15;
        System.out.println(taxRate);

        String passOrFail = (score >= 60) ? "PASS" : "FAIL";
        System.out.println(passOrFail);
    }
}
