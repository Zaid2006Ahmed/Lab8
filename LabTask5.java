import java.util.Scanner;

public class LabTask5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int letterCount = countLetters(input);
        System.out.println("The number of letters in the string: " + letterCount);

        sc.close();
    }

    public static int countLetters(String s) {
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isLetter(ch)) {
                count++;
            }
        }
        return count;
    }
}
 
    

