import java.util.Random;

public class randomnos {
    public static void main(String[] args){
        Random random = new Random();
        double number;
        boolean isHeads;

        number = random.nextInt(1, 101);
        number = random.nextDouble();
        isHeads = random.nextBoolean();
        if(isHeads){
            System.out.println("HEADS");
        }
        else {
            System.out.println("TAILS");
        }

        System.out.println(number);
    }
}
