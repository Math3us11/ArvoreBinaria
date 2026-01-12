public class No {
    private int valor;
    private No direita;
    private No esquerda;
    private int altura;

    public No(int valor) {
        this.valor = valor;
        this.direita = null;
        this.esquerda = null;
    }

    public int getValor() {
        return valor;
    }

    public No getEsquerda() {
        return esquerda;
    }

    public No getDireita() {
        return direita;
    }

    public void SetEsquerda(No esquerda) {
        this.esquerda = esquerda;
    }

    public void SetDireita(No direita) {
        this.direita = direita;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

}