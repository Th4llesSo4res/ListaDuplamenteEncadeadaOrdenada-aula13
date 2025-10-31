public class Principal {

    private static final int TAMANHO_VETOR = 1000;
    private static final int MIN_VALOR = -9999;
    private static final int MAX_VALOR = 9999;

    private static int gerarAleatorio(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static void main(String[] args) {
        int[] vetor = new int[TAMANHO_VETOR];
        for (int i = 0; i < TAMANHO_VETOR; i++) {
            vetor[i] = gerarAleatorio(MIN_VALOR, MAX_VALOR);
        }

        System.out.println("--- 1. Vetor de " + TAMANHO_VETOR + " Números Gerados ---");
        System.out.print("[");
        for (int i = 0; i < 20; i++) {
            System.out.print(vetor[i]);
            if (i < 19) {
                System.out.print(", ");
            }
        }
        System.out.println(", ...]");


        ListaDuplamenteEncadeadaOrdenada lista = new ListaDuplamenteEncadeadaOrdenada();
        System.out.println("\n--- 2. Inserção Ordenada na Lista ---");
        
        for (int numero : vetor) {
            lista.inserirOrdenado(numero);
        }
        System.out.println("Números do vetor inseridos na lista duplamente encadeada em ordem crescente.");
        
        System.out.println("\n--- 3. Impressão da Lista Ordenada ---");
        lista.imprimirCrescente();

        System.out.println("\n--- 4. Impressão da Lista Inversa (Decrescente) ---");
        lista.imprimirDecrescente();

        System.out.println("\n--- 5. Remoção de Números Primos ---");
        lista.removerPrimos();
        System.out.println("Números primos removidos da lista.");

        System.out.println("\n--- 6. Impressão da Lista após Remoção de Primos ---");
        lista.imprimirCrescente();
    }
}