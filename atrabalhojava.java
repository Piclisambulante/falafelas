import java.util.Scanner;

public class NumeroPorExtenso {
    public static void main(String[] args) {
        // Vetor para 0 a 19
        String[] ateDezenove = {
            "zero", "um", "dois", "três", "quatro", "cinco", "seis", "sete", "oito", "nove",
            "dez", "onze", "doze", "treze", "quatorze", "quinze", "dezesseis", "dezessete",
            "dezoito", "dezenove"
        };

        // array para as dezenas (20, 30, 40...)
        String[] dezenas = {
            "", "", "vinte", "trinta", "quarenta", "cinquenta",
            "sessenta", "setenta", "oitenta", "noventa"
        };

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número de 0 a 99: ");
        int numero = sc.nextInt();

        if (numero < 0 || numero > 99) {
            System.out.println("Número fora do intervalo permitido!");
        } else {
            String resultado;
            if (numero < 20) {
                resultado = ateDezenove[numero];
            } else {
                int dez = numero / 10;
                int uni = numero % 10;
                resultado = (uni == 0) ? dezenas[dez] : dezenas[dez] + " e " + ateDezenove[uni];
            }
            System.out.println(resultado);
        }

        sc.close();
    }
} 