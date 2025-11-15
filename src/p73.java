import java.util.Locale;
import java.util.Scanner;

public class p73 {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o numero do mes do seu aniversario: ");
        int mesEscolhido = sc.nextInt();
        String dias;

        switch (mesEscolhido){
            case 1, 3, 5, 7, 8, 10, 12:
                dias = "31 Dias";
                break;
            case 4, 6, 9, 11:
                dias = "30 dias";
                break;
            case 2:
                dias = "28 dias";
                break;
            default:
                dias = "Mes invalido";
                break;
        }

        System.out.printf("O mes do seu aniversario tem: %s%n", dias);

        sc.close();
    }
}