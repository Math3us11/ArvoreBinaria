public class ArvoreBi {

    private No raiz;

    public ArvoreBi() {
        this.raiz = null;
    }

    private No inserirRecursivo(No noAtual, int valor) {
        if (noAtual == null) {
            return new No(valor);
        }

        if (valor < noAtual.getValor()) {
            noAtual.SetEsquerda(inserirRecursivo(noAtual.getEsquerda(), valor));
        } else if (valor > noAtual.getValor()) {
            noAtual.SetDireita(inserirRecursivo(noAtual.getDireita(), valor));
        } else {
            return noAtual; // valor duplicado
        }

        // Atualiza altura e rebalanceia
        atualizarAltura(noAtual);
        return rebalancear(noAtual);
    }

    public void inserirNo(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    public void mostrarArvore() {
        System.out.println("Mostrando elementos da árvore em ordem:");
        mostrarEmOrdem(this.raiz);
        System.out.println(); // Apenas para pular uma linha no final
    }

    /**
     * Método auxiliar recursivo para percorrer a árvore em ordem.
     * 1. Visita o filho da esquerda.
     * 2. Imprime o valor do nó atual.
     * 3. Visita o filho da direita.
     * 
     * @param noAtual O nó que está sendo visitado.
     */
    private void mostrarEmOrdem(No noAtual) {
        // A condição de parada da recursão é encontrar um nó nulo
        if (noAtual != null) {
            // 1. Chama recursivamente para a subárvore esquerda
            mostrarEmOrdem(noAtual.getEsquerda());

            // 2. Imprime o valor do nó atual
            System.out.print(noAtual.getValor() + " ");

            // 3. Chama recursivamente para a subárvore direita
            mostrarEmOrdem(noAtual.getDireita());
        }
    }

    private boolean buscarRecursivo(No noAtual, int valor) {
        if (noAtual == null) {
            return false;
        }
        if (valor == noAtual.getValor()) {
            return true;
        }
        if (valor < noAtual.getValor()) {

            boolean achouNaEsquerda = buscarRecursivo(noAtual.getEsquerda(), valor);
            return achouNaEsquerda;
        } else {
            boolean achouNaDireita = buscarRecursivo(noAtual.getDireita(), valor);
            return achouNaDireita;
        }
    }

    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private void mostrarEmPreOrdemRecursivo(No noAtual) {
        if (noAtual != null) {
            System.out.print(noAtual.getValor() + " ");
            mostrarEmPreOrdemRecursivo(noAtual.getEsquerda());
            mostrarEmPreOrdemRecursivo(noAtual.getDireita());
        }
    }

    public void mostrarEmPreOrdem() {
        mostrarEmPreOrdemRecursivo(raiz);
        System.out.println();
    }

    private void mostrarEmPosOrdemRecursivo(No noAtual) {
        if (noAtual != null) {
            mostrarEmPosOrdemRecursivo(noAtual.getEsquerda());
            mostrarEmPosOrdemRecursivo(noAtual.getDireita());
            System.out.print(noAtual.getValor() + " ");
        }
    }

    public void mostrarEmPosOrdem() {
        mostrarEmPosOrdemRecursivo(raiz);
        System.out.println();
    }

    // public Integer minimoRec(No noAtual){
    // if(noAtual.getEsquerda() == null){
    // return noAtual.getValor();
    // }
    // return minimoRec(noAtual.getEsquerda());
    // }

    // public Integer minimo(){

    // if(raiz == null){
    // return null;
    // }
    // return minimoRec(raiz);

    // }

    public Integer minimo() {
        if (raiz == null) {
            return null;
        }
        No noAtual = raiz;
        while (noAtual.getEsquerda() != null) {
            noAtual = noAtual.getEsquerda();
        }
        return noAtual.getValor();
    }

    // public Integer maximoRec(No noAtual){
    // if(noAtual.getDireita() == null){
    // return noAtual.getValor();
    // }

    // return maximoRec(noAtual.getDireita());
    // }

    // public Integer maximo(){
    // if(raiz == null){
    // return null;
    // }
    // return maximoRec(raiz);
    // }

    public Integer maximo() {
        if (raiz == null) {
            return null;
        }
        No noAtual = raiz;
        while (noAtual.getDireita() != null) {
            noAtual = noAtual.getDireita();
        }
        return noAtual.getValor();
    }

    public int altura(No noAtual) {
        if (noAtual == null) {
            return 0;
        } else {
            return noAtual.getAltura();
        }
    }

    public void atualizarAltura(No noAtual) {
        int altEsq;
        if (noAtual.getEsquerda() == null) {
            altEsq = 0;
        } else {
            altEsq = noAtual.getEsquerda().getAltura();
        }

        int altDir;
        if (noAtual.getDireita() == null) {
            altDir = 0;
        } else {
            altDir = noAtual.getDireita().getAltura();
        }

        int maior;
        if (altEsq > altDir) {
            maior = altEsq;
        } else {
            maior = altDir;
        }
        noAtual.setAltura(maior + 1);
    }

    public int fatorBalanceamento(No noAtual) {
        if (noAtual == null) {
            return 0;
        }

        int altEsq = altura(noAtual.getEsquerda());
        int altDir = altura(noAtual.getDireita());

        return altEsq - altDir;
    }

    public void mostrarFB() {
        System.out.println("Fator de balanceamento da árvore: " + fatorBalanceamento(raiz));
    }

    private No rotacaoEsquerda(No noAtual) {
        No novoPai = noAtual.getDireita();
        No filhoEsquerdo = novoPai.getEsquerda();

        novoPai.SetEsquerda(noAtual);
        noAtual.SetDireita(filhoEsquerdo);

        atualizarAltura(noAtual);
        atualizarAltura(novoPai);

        return novoPai;
    }

    private No rotacaoDireita(No noAtual) {
        No novoPai = noAtual.getEsquerda();
        No filhoDireito = novoPai.getDireita();

        novoPai.SetDireita(noAtual);
        noAtual.SetEsquerda(filhoDireito);

        atualizarAltura(noAtual);
        atualizarAltura(novoPai);

        return novoPai;
    }

    private No rebalancear(No noAtual) {
        if (noAtual == null) {
            return null;
        }

        int fb = fatorBalanceamento(noAtual);

        if (fb > 1) {
            int fbEsq = fatorBalanceamento(noAtual.getEsquerda());
            if (fbEsq < 0) {

                noAtual.SetEsquerda(rotacaoEsquerda(noAtual.getEsquerda()));
            }
            return rotacaoDireita(noAtual);
        }

        if (fb < -1) {
            int fbDir = fatorBalanceamento(noAtual.getDireita());
            if (fbDir > 0) {

                noAtual.SetDireita(rotacaoDireita(noAtual.getDireita()));
            }
            return rotacaoEsquerda(noAtual);
        }

        return noAtual;
    }
}