// Create a program that prompts the user to enter two numbers. 
//Create a methodto determine the minimum of the two numbers. 
//Finally, display the results to the user.
import java.util.Scanner;
public class TwoMethods {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {

        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user to enter two numbers
        System.out.print("Enter the first number: ");
        double dNum1 = scanner.nextDouble();
        
        System.out.print("Enter the second number: ");
        double dnum2 = scanner.nextDouble();
        
        // Call the method to find the minimum of the two numbers
        double minimum = findMinimum(dNum1, dnum2);
        
        // Display the result to the user
        System.out.println("The minimum of " + dNum1 + " and " + dnum2 + " is: " + minimum);
        
        scanner.close();
    }
    
    public static double findMinimum(double a, double b) {
        return Math.min(a, b);
    }
}