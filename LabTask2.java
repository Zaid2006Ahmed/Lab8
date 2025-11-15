import java.util.Scanner;
	public class LabTask2 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);
        
			System.out.print("Enter an integer: ");
        			int number = sc.nextInt();
				
			System.out.println("The reversed number is: " + reverse(number));

        		if (isPalindrome(number)) {
            			System.out.println(number + " is a palindrome."); }
        		else {
            			System.out.println(number + " is not a palindrome."); }

        		sc.close();
    		}

    		public static int reverse(int number) {
        		int reversed = 0;
        		while (number != 0) {
            			int digit = number % 10;
            			reversed = reversed * 10 + digit;
            			number /= 10;
        		}
        		return reversed;
    		}

    		public static boolean isPalindrome(int number) {
        		return number == reverse(number);
    		}
}
