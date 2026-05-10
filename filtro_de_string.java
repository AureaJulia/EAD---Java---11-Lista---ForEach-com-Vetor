public class filtro_de_string {
    public static void main(String[] args) {
        // 1. Criar um vetor de String com 10 palavras variadas
        String[] palavras = {
                "java", "programacao", "sol", "computador", "teclado",
                "monitor", "oi", "desenvolvimento", "mouse", "casa"
        };

        System.out.println("Palavras com mais de 5 letras:");

        // 2. Usar o For Each para percorrer o vetor
        for (String palavra : palavras) {
            // 3. Imprimir apenas as palavras que possuem mais de 5 letras
            if (palavra.length() > 5) {
                System.out.println(palavra);
            }
        }
    }
}

