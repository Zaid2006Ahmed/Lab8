import java.util.Scanner;

public class LabTask6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter lowercase words seperated by space: ");
        String line = sc.nextLine();

        String result = "";
        String word = "";

        for(int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if(ch != ' ') {
                word += ch;
            } else {
                result += capitalize(word) + " ";
                word = "";
            }
        }

        result += capitalize(word);

        System.out.println(result);
        sc.close();
    }

    public static String capitalize(String lower_case_word) {
        if(lower_case_word.isEmpty()) {
            return "";
        }
        return Character.toUpperCase(lower_case_word.charAt(0)) + lower_case_word.substring(1);
    }
}

