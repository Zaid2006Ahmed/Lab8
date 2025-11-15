import java.util.Scanner;

public class LabTask7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        printMatrix(n);

        sc.close();
    }

    public static void printMatrix(int n) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                int value = (int)(Math.random() * 2);
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
 
    

