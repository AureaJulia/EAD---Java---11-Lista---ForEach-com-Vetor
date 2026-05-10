public class vetor_de_objetos {
    public static void main(String[] args) {
        // 1. Criação do vetor de char com 20 letras (A-Z)
        char[] letras = {
                'A', 'b', 'c', 'E', 'f', 'g', 'H', 'i', 'j', 'K',
                'l', 'm', 'N', 'o', 'p', 'Q', 'r', 's', 't', 'U'
        };

        int contadorVogais = 0;

        // 2. Uso do For Each para percorrer o vetor
        for (char letra : letras) {
            // Converte para minúsculo para facilitar a verificação
            char letraMinuscula = Character.toLowerCase(letra);

            // 3. Verificação se é vogal
            if (letraMinuscula == 'a' || letraMinuscula == 'e' || letraMinuscula == 'i' ||
                    letraMinuscula == 'o' || letraMinuscula == 'u') {
                contadorVogais++;
            }
        }

        // Exibição do resultado
        System.out.println("Vetor: " + java.util.Arrays.toString(letras));
        System.out.println("Quantidade de vogais: " + contadorVogais);
    }
}
