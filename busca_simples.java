public class busca_simples {
    public static void main(String[] args) {
        double[] notas = {8.5,4.2,10.0,6.0,7.4,3.0,8.0,9.5};
        System.out.println("Verificando notas...");
        for (double n:notas){
            if (n<5.0){
                System.out.println("ALERTA: Nota baixa encontrada: "+n);
            }
        }
    }
}
