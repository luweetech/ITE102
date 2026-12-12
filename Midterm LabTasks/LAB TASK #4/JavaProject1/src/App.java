
import java.util.Scanner;
import MyPackage.MyClass;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = -1;
        do {
            System.out.println("\n---------------------------------------------");
            System.out.println("              M E N U  O P T I O N S");
            System.out.println("---------------------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.println("---------------------------------------------");
            try {
                System.out.print("Enter your Choice: ");
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter temperature in Celsius: ");
                        double celsius = sc.nextDouble();

                        double fahrenheit =
                            MyClass.celsiusToFahrenheit(celsius);

                        System.out.println("Temperature in Fahrenheit: " + fahrenheit + " F");
                        break;
                    case 2:
                        System.out.print("Enter an integer: ");
                        int number = sc.nextInt();

                        if (MyClass.isEven(number)) {
                            System.out.println(number + " is Even.");
                        } else {
                            System.out.println(number + " is Odd.");
                        }
                        break;
                    case 3:
                        System.out.print("Enter inches: ");
                        double inches = sc.nextDouble();

                        MyClass.inchesToCmConverter(inches);
                        break;
                    case 4:
                        System.out.print("Enter length: ");
                        double length = sc.nextDouble();

                        System.out.print("Enter width: ");
                        double width = sc.nextDouble();

                        double area = MyClass.areaOfRectangle(length, width);

                        System.out.println("Area of Rectangle: " + area);
                        break;
                    case 5:
                        System.out.print("Enter starting number: ");
                        int start = sc.nextInt();

                        System.out.print("Enter ending number: ");
                        int end = sc.nextInt();
                        
                        if (start > end) {
                            System.out.println(
                                "Invalid range! Starting number must be less than or equal to ending number.");
                        } else {
                            int sum =
                                MyClass.addRangeOfNumbers(start, end);

                            System.out.println(
                                "The sum of the numbers between "
                                + start + " and " + end + " is: " + sum);
                        }
                        break;
                    case 0:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        System.out.println(
                            "Invalid choice! Please enter a number between 0 and 5.");
                }
            } catch (Exception e) {
                System.out.println(
                    "Invalid input. Please enter numbers only.");
                sc.nextLine();
                choice = -1;
            }
        } while (choice != 0);
        sc.close();
    }
}
