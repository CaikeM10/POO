import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor do raio da circunferência: ");
        double raioDoUsuario = scanner.nextDouble();

        Circunferencia minhaCircunferencia = new Circunferencia();

        minhaCircunferencia.setRaio(raioDoUsuario);

        double areaCalculada = minhaCircunferencia.area();

        System.out.println("A área da circunferência é: " + areaCalculada);

        scanner.close();
    }
}