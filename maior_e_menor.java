import java.util.Random;
import java.util.Arrays;

public class maior_e_menor {
    public static void main(String[] args) {
        int[] numeros = new int[12];
        Random random = new Random();

        // 1. Preenchendo o vetor com valores aleatórios (ex: 0 a 99)
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100);
        }

        // Exibir o vetor gerado
        System.out.println("Vetor: " + Arrays.toString(numeros));

        // 2. Inicializando variáveis com o primeiro elemento
        int maior = numeros[0];
        int menor = numeros[0];

        // 3. Utilizando For Each para encontrar maior e menor
        for (int num : numeros) {
            if (num > maior) {
                maior = num;
            }
            if (num < menor) {
                menor = num;
            }
        }

        // 4. Exibindo resultados
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
    }
}
