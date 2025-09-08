import java.util.Scanner;

public class ConversorTemperatura {

    public double temperaturaEmCelsius;
    public double temperaturaEmFahrenheit;
    public double temperaturaEmKelvin;

    public void obterDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        temperaturaEmCelsius = leitor.nextDouble();

        converterTemperatura();

    }

    public void converterTemperatura(){
        temperaturaEmFahrenheit = (temperaturaEmCelsius * 1.8) + 32;
        temperaturaEmKelvin = temperaturaEmCelsius + 273.15;
        exibirTemperaturas();
    }

    public void exibirTemperaturas(){
        System.out.println(temperaturaEmCelsius + "ºC equivalem a:");
        System.out.println(temperaturaEmFahrenheit + "ºF (Fahrenheit)");
        System.out.println(temperaturaEmKelvin + "ºK (Kelvin)");
    }

}
