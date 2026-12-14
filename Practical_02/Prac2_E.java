import java.util.Scanner;

public class Prac2_E {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();

        int greatest = (a > b) ? a : b;
        if (a == b) {
            System.out.println("Both numbers are equal");
        }
        else {
            System.out.println("Greatest Number = " + greatest);
        }
        sc.close();
    }
}
