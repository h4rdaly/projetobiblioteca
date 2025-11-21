public class ListaEncadeada {

    private No inicio;
    private int tamanho;

    public ListaEncadeada() {
        this.inicio = null;
        this.tamanho = 0;
    }

    public void inserirInicio(Livro livro) {
        No novo = new No(livro);
        novo.prox = inicio;
        inicio = novo;
        tamanho++;
    }

    public void inserirFim(Livro livro) {
        No novo = new No(livro);
        if (inicio == null) {
            inicio = novo;
        } else {
            No atual = inicio;
            while (atual.prox != null) {
                atual = atual.prox;
            }
            atual.prox = novo;
        }
        tamanho++;
    }

    public void inserirPosicao(Livro livro, int pos) {
        if (pos < 0 || pos > tamanho)
            throw new IllegalArgumentException("Posição inválida.");

        if (pos == 0) {
            inserirInicio(livro);
            return;
        }

        No novo = new No(livro);
        No atual = inicio;

        for (int i = 0; i < pos - 1; i++)
            atual = atual.prox;

        novo.prox = atual.prox;
        atual.prox = novo;
        tamanho++;
    }

    public Livro removerInicio() {
        if (inicio == null)
            return null;

        Livro removido = inicio.livro;
        inicio = inicio.prox;
        tamanho--;
        return removido;
    }

    public Livro removerFim() {
        if (inicio == null)
            return null;

        if (inicio.prox == null)
            return removerInicio();

        No atual = inicio;
        while (atual.prox.prox != null) {
            atual = atual.prox;
        }

        Livro removido = atual.prox.livro;
        atual.prox = null;
        tamanho--;
        return removido;
    }

    public Livro removerPosicao(int pos) {
        if (pos < 0 || pos >= tamanho)
            throw new IllegalArgumentException("Posição inválida.");

        if (pos == 0)
            return removerInicio();

        No atual = inicio;
        for (int i = 0; i < pos - 1; i++)
            atual = atual.prox;

        Livro removido = atual.prox.livro;
        atual.prox = atual.prox.prox;
        tamanho--;
        return removido;
    }

    public int verificarPosicao(String titulo) {
        No atual = inicio;
        int pos = 0;

        while (atual != null) {
            if (atual.livro.getTitulo().equalsIgnoreCase(titulo))
                return pos;
            atual = atual.prox;
            pos++;
        }
        return -1;
    }

    public void listar() {
        No atual = inicio;
        while (atual != null) {
            System.out.println(atual.livro);
            atual = atual.prox;
        }
    }

    public Livro pesquisar(String titulo) {
        No atual = inicio;
        while (atual != null) {
            if (atual.livro.getTitulo().equalsIgnoreCase(titulo))
                return atual.livro;
            atual = atual.prox;
        }
        return null;
    }

}



