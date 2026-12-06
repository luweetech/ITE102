import java.util.Scanner;
public class StudentGradeMan {
     static double getAverage(double gr1, double gr2, double gr3){
        return (gr1 + gr2 + gr3) /3;
    }
     static String getRemark(double average){
        if (average >= 60){
            return "Passed";
        }else {
            return "Failed";
        }
    }
 
    static void studInfo(int studNum, String studName, String course, String yearLevel) {
        System.out.println("------------------------------------");
        System.out.println("Student Number      : " + studNum);
        System.out.println("Student Name        : " + studName);
        System.out.println("Course              : " + course);
        System.out.println("Year Level          : " + yearLevel);
    }
    static String getEquiv(double avg, char choice) {
        switch ( Character.toUpperCase(choice)) {
            case 'L':        
        if (avg >= 90) {
            return "A";
        } else if (avg >= 83) {
            return "B";
        } else if (avg >= 75) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";
        }
       
            case 'N':
        if (avg >= 90) {
            return "4.00";
        } else if (avg >= 83) {
            return "3.00";
        } else if (avg >= 75) {
            return "2.00";
        } else if (avg >= 60) {
            return "1.00";
        } else {
            return "0.00";
        }
            default:
                return "Invalid choice";
        }
    }
    static void displayResult(double average, char choice, String equiv, String remark) {
        System.out.println("------------------------------------");
        System.out.printf("Average is: %.2f%n", average);
        if (Character.toUpperCase(choice) == 'L') {
            System.out.println("Letter Grade is     : " + equiv);
        } else if (Character.toUpperCase(choice) == 'N') {
            System.out.println("Numerical Grade is  : " + equiv);
        }
        System.out.println("Remark is: " + remark);
        System.out.println("------------------------------------");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentGradeMan sgm = new StudentGradeMan();
            System.out.println("Enter Student Information...");
            System.out.print("Student Number: ");
            int studNum = sc.nextInt();
            sc.nextLine();
            System.out.print("Student Name: ");
            String studName = sc.nextLine();
            System.out.print("Course: ");
            String course = sc.nextLine();
            System.out.print("Year Level: ");
            String yearLevel = sc.nextLine();
            sc.nextLine();
            sgm.studInfo(studNum, studName, course, yearLevel);
            System.out.println("-------------------------------------");
 
 
        System.out.println("Enter Grades...");
        System.out.print("Grade 1   : ");
        double gr1 = sc.nextDouble();
        System.out.print("Grade 2   : ");
        double gr2 = sc.nextDouble();
        System.out.print("Grade 3   : ");
        double gr3 = sc.nextDouble();
        System.out.println("-------------------------------------");
        System.out.print("Display Letter Grad or Numerical Grade [L|N]?: ");
        char choice = sc.next().charAt(0);
        sc.nextLine();
        System.out.println("-------------------------------------");
        System.out.println("Details: " + studNum + " " + course + " " + yearLevel);
        System.out.println("Full Name: " + studName);
        System.out.println("-------------------------------------");
       double avg = sgm.getAverage(gr1, gr2, gr3);
       String equiv = sgm.getEquiv(avg, choice);
       String remark = sgm.getRemark(avg);
       sgm.displayResult(avg, choice, equiv, remark);
   
 
        sc.close();
    }
}