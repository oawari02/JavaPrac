public class Prac1_E {
    public static void main(String[] args) {
        String name = "Rahul";
        int subject1 = 85;
        int subject2 = 92;
        int subject3 = 88;
        int subject4 = 79;
        int subject5 = 95;

        final int TOTAL_MARKS = 500;

        int total = (subject1 + subject2 + subject3 + subject4 + subject5);
        double percentage = (double)total / TOTAL_MARKS * 100;

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Maximum Marks: " + TOTAL_MARKS);
        System.out.println("Percentage: " + percentage);

    }
}
