import java.util.Scanner;

public class verificação_de_duplicatas {
    public static void main(String[] args) {
        // 1. Criar e inicializar o vetor de inteiros
        int[] numeros = {5, 10, 25, 10, 30, 5, 10, 45, 10, 2};
        int contador = 0;

        Scanner scanner = new Scanner(System.in);

        // 2. Pedir para o usuário digitar um número
        System.out.print("Digite um número para verificar a quantidade de ocorrências: ");
        int numeroBusca = scanner.nextInt();

        // 3. Usar o For Each para contar as ocorrências
        for (int numero : numeros) {
            if (numero == numeroBusca) {
                contador++;
            }
        }

        // 4. Exibir o resultado
        System.out.println("O número " + numeroBusca + " aparece " + contador + " vezes no vetor.");

        scanner.close();
    }
}
