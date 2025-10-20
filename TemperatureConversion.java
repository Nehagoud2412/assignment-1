public class TemperatureConversion {
    public static void main(String[] args) {
        double celsius = 25; // Example Celsius value
        double fahrenheit = (celsius * 9 / 5) + 32; // Implicit conversion
        System.out.println("Celsius to Fahrenheit: " + fahrenheit);

        double f = 98.6; // Example Fahrenheit value
        double c = (f - 32) * 5 / 9; // Explicit conversion
        System.out.println("Fahrenheit to Celsius: " + c);
    }
}