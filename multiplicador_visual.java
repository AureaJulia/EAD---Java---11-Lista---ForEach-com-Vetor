public class multiplicador_visual {
    public static void main(String[] args) {
        // 1. Cria um vetor de inteiros de 1 a 10
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int multiplicador = 5;

        System.out.println("--- Tabuada do " + multiplicador + " ---");

        // 2. Use o For Each para imprimir a tabuada
        for (int numero : numeros) {
            int resultado = multiplicador * numero;
            // Ex: "5 x 1 = 5"
            System.out.println(multiplicador + " x " + numero + " = " + resultado);
        }
    }
}
