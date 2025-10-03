import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner inputScanner = new Scanner(System.in);
        System.out.println();
        System.out.println("Digite o valor do salário: ");
        float wage = inputScanner.nextFloat();
        System.out.println("Digite o valor do beneficios: ");
        float valore = inputScanner.nextFloat();

        float impost = 0;
        if (wage >= 0 && wage <= 1100) {
            impost = 0.05F * wage;
            System.out.println("Valor do salário é: " + wage);
        } else if (wage >= 1100 && wage <= 2500) {
            impost = 0.10F * wage;
            System.out.println("Valor do salário é: " + wage);
        }
        if (wage > 2501) {
            impost = 0.15F * wage;
            System.out.println("Valor do salário é: " + wage);
        }
        float exit = wage - impost + valore;
        System.out.println(String.format("%.2f", exit));
    }
}
