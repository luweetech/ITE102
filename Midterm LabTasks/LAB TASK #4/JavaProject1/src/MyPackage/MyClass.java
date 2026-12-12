package MyPackage;

public class MyClass {

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void inchesToCmConverter(double inches) {
        double centimeters = inches * 2.4;
        System.out.println("Equivalent centimeters: " + centimeters + " cm");
    }

    public static double areaOfRectangle(double length, double width) {
        return length * width;
    }

    public static int addRangeOfNumbers(int start, int end) {

        if (start > end) {
            return 0;
        }

        return start + addRangeOfNumbers(start + 1, end);
    }
}