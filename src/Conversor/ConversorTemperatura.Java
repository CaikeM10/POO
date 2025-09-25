public class ConversorTemperatura {

   usParaFahrenheit(double celsius) {
        return (9.0 * celsius / 5.0) + 32.0;
    }

   
    public static double celsiusParaKelvin(double celsius) {
        return celsius + 273.15;
    }

    public static double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    
    public static double fahrenheitParaKelvin(double fahrenheit) {
        double celsius = fahrenheitParaCelsius(fahrenheit);
        return celsiusParaKelvin(celsius);
    }

   
    public static double kelvinParaCelsius(double kelvin) {
        return kelvin - 273.15;
    }
        
    public static double kelvinParaFahrenheit(double kelvin) {
        double celsius = kelvinParaCelsius(kelvin);
        return celsiusParaFahrenheit(celsius);
    }
}