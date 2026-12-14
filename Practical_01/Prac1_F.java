import java.util.Scanner;

public class Prac1_F {
    public static void main(String[] args) {
        String name, rollNumber;
        double marks1,marks2,marks3,total,percentage;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Name");
        name = sc.nextLine();
        System.out.println("Enter roll number");
        rollNumber = sc.next();
        System.out.println("Enter Marks1");
        marks1 = sc.nextDouble();
        System.out.println("Enter Marks2");
        marks2 = sc.nextDouble();
        System.out.println("Enter Marks3");
        marks3 = sc.nextDouble();

        total = marks1 + marks2 + marks3;
        percentage = (total) / (300) * 100; 

        System.out.println("---/Student Record/---");
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage);
    }
}
