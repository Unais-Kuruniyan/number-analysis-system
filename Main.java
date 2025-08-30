import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter an integer");
        int number = scanner.nextInt();
        isPositiveNumber(number);
        isEvenNumber(number);
        squareOfNUmber(number);
        factorialOfNumber(number);

    }

    public static void isPositiveNumber(int number) {
        if (number > 0) {
            System.out.println("the number " + number + " is a positive number");

        } else if (number < 0) {
            System.out.println("the number " + number + " is a negative number");

        } else {
            System.out.println("you entered the '0'");
        }
    }

    public static void isEvenNumber(int number) {
        if (number % 2 == 0) {
            System.out.println("the number " + number + " is a Even number");

        } else if (number % 2 == 1) {
            System.out.println("the number " + number + " is a Odd number");

        }
    }

    public static void squareOfNUmber(int number) {
        int squareNumber = number * number;
        System.out.println("Square of " + number + " is " + squareNumber);
    }

    public static void factorialOfNumber(int number){
        int factorialNumber=1;
        for (int i=1;i<=number;i++){
            
            factorialNumber=i*factorialNumber;
        }
        System.out.println("The Factorial number of "+number+ " is "+factorialNumber);
    }
    
}