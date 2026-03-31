// Addition program that displays the sum of two integers
// Using Scanner to get inuts from the user
import java.util.Scanner;  // Program uses class Scanner to obtain input from the user
public class Addition {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // Create a Scanner object to read input from the user
// Declare variables to store the two numbers and their sum
        int num1;
        int num2;
        int sum;

   // Prompt the user to enter the first number and read it from the console
       System.out.println("Enter the first number: ");
        num1 = input.nextInt();

   // Prompt the user to enter the second number and read it from the console
        System.out.println("Enter the second number: ");
        num2 =  input.nextInt();

        // Calculate the sum of the two numbers
        sum = num1 + num2;

        // The output statement to display the result of the addition
        System.out.print("The sum is: " );
        System.out.println(sum);


        input.close(); // Closing the Scanner object to prevent memory leaks


    } // end of main method
    
} // end of class Addition
