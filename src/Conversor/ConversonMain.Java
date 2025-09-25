public class Main {
    public static void main(String[] args) {
        double temperaturaCelsius = 25.0;

       
        double fahrenheit = ConversorTemperatura.celsiusParaFahrenheit(temperaturaCelsius);
        System.out.println(temperaturaCelsius + "°C é igual a " + fahrenheit + "°F");

        double kelvin = ConversorTemperatura.celsiusParaKelvin(temperaturaCelsius);
        System.out.println(temperaturaCelsius + "°C é igual a " + kelvin + "K");

   
        double tempFahrenheit = 77.0;
        double celsius = ConversorTemperatura.fahrenheitParaCelsius(tempFahrenheit);
        System.out.println(tempFahrenheit + "°F é igual a " + celsius + "°C");

        double tempKelvin = 298.15;
        double fahrenheitResult = ConversorTemperatura.kelvinParaFahrenheit(tempKelvin);
        System.out.println(tempKelvin + "K é igual a " + fahrenheitResult + "°F");
    }
}   