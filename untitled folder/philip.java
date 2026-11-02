import java.util.ArrayList;
import java.util.Scanner;

public class philip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> grades = new ArrayList<>();
        int n = 0;
        int sum = 0;
        int passed = 0;
        int failed = 0;
        int highest = 0;
        int lowest = 0;
        double average = 0.0;
        String name = "";
        int grade = 0;
        String remark = "";

        System.out.println("===== STUDENT GRADE MANAGEMENT SYSTEM =====");
        System.out.print("Enter number of students: ");
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student " + (i + 1) + " name: ");
            name = sc.next();
            System.out.print("Enter grade: ");
            grade = sc.nextInt();
            
            names.add(name);
            grades.add(grade);
            sum += grade;
            
            if (grade >= 75) 
                passed++;
            else failed++;
        }

        System.out.println("===== GRADE REPORT =====");
        System.out.printf("Student", "Grade", "Remark");
        
        highest = grades.get(0);
        lowest = grades.get(0);

        for (int i = 0; i < n; i++) {
            grade = grades.get(i);
            
            if (grade >= 90) 
                remark = "Excellent";
            else if (grade >= 80) 
                remark = "Very Good";
            else if (grade >= 75) 
                remark = "Passed";
            else 
                remark = "Failed";
            
            System.out.printf(names.get(i), grade, remark);
            
            if (grade > highest) 
                highest = grade;
            if (grade < lowest) 
                lowest = grade;
        }

        average = (double) sum / n;
        System.out.println("Average Grade: " + average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);
        System.out.println("Students Passed: " + passed);
        System.out.println("Students Failed: " + failed);
    }
}