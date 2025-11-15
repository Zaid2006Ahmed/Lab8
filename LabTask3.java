import java.util.Scanner;

public class LabTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();
        System.out.print("Enter third number: ");
        double num3 = sc.nextDouble();

        displaySortedNumbers(num1, num2, num3);

        sc.close();
    }

    public static void displaySortedNumbers(double num1, double num2, double num3) {
        if(num1 > num2) {
            double temp = num1;
            num1 = num2;
            num2 = temp;
        }
        if(num1 > num3) {
            double temp = num1;
            num1 = num3;
            num3 = temp;
        }
        if(num2 > num3) {
            double temp = num2;
            num2 = num3;
            num3 = temp;
        }

        System.out.println("Numbers in increasing order: " + num1 + " " + num2 + " " + num3);
    }
}
