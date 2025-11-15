import java.util.Scanner;
	public class LabTask1 {

		static Scanner sc = new Scanner(System.in);
		public static void main(String[] args) {
		
			System.out.print("Enter an integer to calculate its digits sum: ");
				int n = sc.nextInt();
			System.out.println("The sum of the digits is: " + sumDigits(n) );
		
			System.out.print("Enter an integer to be displayed in reverse order: ");
				int number = sc.nextInt();
			System.out.print("The reverse of the given integer is: ");
			reverse(number); }	

		public static int sumDigits(long n) {
			int sum = 0;
   			        while (n != 0) {
        			sum += n % 10;
        			n /= 10; }	
    			return sum; }
				
		public static void reverse(int number) {
    			while (number != 0) {
        		int digit = number % 10;
        		System.out.print(digit);
        		number /= 10; }
    
    			System.out.println(); }

	
	}













