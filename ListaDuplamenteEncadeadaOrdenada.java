class ListaDuplamenteEncadeadaOrdenada {
    No cabeca;

    public ListaDuplamenteEncadeadaOrdenada() {
        this.cabeca = null;
    }

    public void inserirOrdenado(int dado) {
        No novoNo = new No(dado);

        if (cabeca == null || dado < cabeca.dado) {
            novoNo.proximo = cabeca;
            if (cabeca != null) {
                cabeca.anterior = novoNo;
            }
            cabeca = novoNo;
            return;
        }

        No atual = cabeca;
        while (atual.proximo != null && atual.proximo.dado < dado) {
            atual = atual.proximo;
        }

        novoNo.proximo = atual.proximo;
        novoNo.anterior = atual;

        if (atual.proximo != null) {
            atual.proximo.anterior = novoNo;
        }
        atual.proximo = novoNo;
    }

    public void imprimirCrescente() {
        No atual = cabeca;
        if (atual == null) {
            System.out.println("Lista Vazia.");
            return;
        }
        System.out.print("Lista (Crescente): [");
        while (atual != null) {
            System.out.print(atual.dado);
            if (atual.proximo != null) {
                System.out.print(", ");
            }
            atual = atual.proximo;
        }
        System.out.println("]");
    }

    public void imprimirDecrescente() {
        No atual = cabeca;
        if (atual == null) {
            System.out.println("Lista Vazia.");
            return;
        }
        
        while (atual.proximo != null) {
            atual = atual.proximo;
        }

        System.out.print("Lista (Decrescente): [");
        while (atual != null) {
            System.out.print(atual.dado);
            if (atual.anterior != null) {
                System.out.print(", ");
            }
            atual = atual.anterior;
        }
        System.out.println("]");
    }

    private boolean ehPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    private void removerNo(No noParaRemover) {
        if (noParaRemover == null) {
            return;
        }

        if (noParaRemover.anterior == null) {
            cabeca = noParaRemover.proximo;
            if (cabeca != null) {
                cabeca.anterior = null;
            }
        } else {
            noParaRemover.anterior.proximo = noParaRemover.proximo;
            
            if (noParaRemover.proximo != null) {
                noParaRemover.proximo.anterior = noParaRemover.anterior;
            }
        }
    }

    public void removerPrimos() {
        No atual = cabeca;
        No proximoNo;
        
        while (atual != null) {
            proximoNo = atual.proximo;
            
            if (ehPrimo(atual.dado) || ehPrimo(-atual.dado)) {
                removerNo(atual);
            }
            
            atual = proximoNo;
        }
    }
}