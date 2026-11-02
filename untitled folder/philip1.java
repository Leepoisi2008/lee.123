import java.util.ArrayList;
import java.util.Scanner;

public class philip1 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> grades = new ArrayList<>();
        int n = 0;
        
        System.out.print("Enter number of students: ");
        n = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ":");
            addStudent(names, grades);
        }
        
        System.out.println("===== STUDENT GRADE REPORT =====");
        displayStudents(names, grades);
        System.out.println("Average Grade: " + calculateAverage(grades));
        System.out.println("Highest Grade: " + findHighestGrade(grades));
        System.out.println("Lowest Grade: " + findLowestGrade(grades));
    }
    
    static void addStudent(ArrayList<String> names, ArrayList<Double> grades) {
        String name = "";
        double grade = 0.0;
        System.out.print("Enter name: ");
        name = sc.next();
        System.out.print("Enter grade: ");
        grade = sc.nextDouble();
        names.add(name);
        grades.add(grade);
    }
    
    static void displayStudents(ArrayList<String> names, ArrayList<Double> grades) {
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i + 1) + ". " + names.get(i) + " - " + grades.get(i));
        }
    }
    
    static double calculateAverage(ArrayList<Double> grades) {
        double sum = 0.0;
        for (double grade : grades) {
            sum += grade;
        }
        return grades.isEmpty() ? 0 : sum / grades.size();
    }
    
    static double findHighestGrade(ArrayList<Double> grades) {
        double highest = grades.get(0);
        for (double grade : grades) {
            if (grade > highest) 
                highest = grade;
        }
        return highest;
    }
    
    static double findLowestGrade(ArrayList<Double> grades) {
        double lowest = grades.get(0);
        for (double grade : grades) {
            if (grade < lowest) 
                lowest = grade;
        }
        return lowest;
    }
}