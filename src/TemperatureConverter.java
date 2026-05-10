import java.util.Scanner;

public class TemperatureConverter {


    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }


    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Temperature Converter =====");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();

            if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.print("Enter temperature value: ");
            double temp = input.nextDouble();

            double result;

            switch (choice) {
                case 1:
                    result = celsiusToFahrenheit(temp);
                    System.out.println(temp + " °C = " + result + " °F");
                    break;

                case 2:
                    result = fahrenheitToCelsius(temp);
                    System.out.println(temp + " °F = " + result + " °C");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (true);

        input.close();
    }
}