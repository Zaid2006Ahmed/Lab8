import java.util.Scanner;

public class LabTask8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int vowelCount = countVowels(s);
        System.out.println("Number of vowels in the string: " + vowelCount);

        sc.close();
    }

    public static int countVowels(String s) {
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }
}

