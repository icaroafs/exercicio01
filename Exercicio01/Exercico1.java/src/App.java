import java.util.Scanner;

// Nome: Icaro Alves Ferreira Sales
// Matrícula: 1261931933

public class App {

    public static void main(String[] args) throws Exception {
        
        Scanner entrada = new Scanner(System.in);

        System.out.print("numero inteiro:");
        int numero = entrada.nextInt();

        if (numero %2 == 0) {
            System.out.println(numero + " é par.");
        } else {
            System.out.println(numero + " é ímpar.");
        }

        entrada.close();
    }
}