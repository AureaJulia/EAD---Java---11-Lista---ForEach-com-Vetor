public class media_aritmetica {
    public static void main(String[] args) {
        // 1. Criando o vetor com 10 números reais
        double[] numeros = {10.5, 8.0, 7.2, 9.1, 5.5, 4.0, 6.8, 8.5, 3.2, 7.7};

        double soma = 0;

        // 2. Usando For Each para somar os valores
        for (double n : numeros) {
            soma += n;
        }

        // 3. Calculando a média fora do laço
        double media = soma / numeros.length;
        System.out.printf("Média: %.2f%n", media);

        // 4. Usando For Each para contar quem está acima da média
        int acimaDaMedia = 0;
        for (double n : numeros) {
            if (n > media) {
                acimaDaMedia++;
            }
        }

        System.out.println("Quantidade de valores acima da média: " + acimaDaMedia);
    }
}
