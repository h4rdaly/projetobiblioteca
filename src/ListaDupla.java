public class ListaDupla {
    private NoDuplo inicio;
    private NoDuplo fim;
    private int tamanho;

    public ListaDupla() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void inserirInicio(Livro livro) {
        NoDuplo novo = new NoDuplo(livro);

        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.prox = inicio;
            inicio.ant = novo;
            inicio = novo;
        }
        tamanho++;
    }

    public void inserirFim(Livro livro) {
        NoDuplo novo = new NoDuplo(livro);

        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.prox = novo;
            novo.ant = fim;
            fim = novo;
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
        if (pos == tamanho) {
            inserirFim(livro);
            return;
        }

        NoDuplo novo = new NoDuplo(livro);
        NoDuplo atual = inicio;

        for (int i = 0; i < pos; i++)
            atual = atual.prox;

        novo.prox = atual;
        novo.ant = atual.ant;
        atual.ant.prox = novo;
        atual.ant = novo;

        tamanho++;
    }

    public Livro removerInicio() {
        if (inicio == null)
            return null;

        Livro removido = inicio.livro;

        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.prox;
            inicio.ant = null;
        }
        tamanho--;
        return removido;
    }

    public Livro removerFim() {
        if (fim == null)
            return null;

        Livro removido = fim.livro;

        if (inicio == fim) {
            inicio = fim = null;
        } else {
            fim = fim.ant;
            fim.prox = null;
        }

        tamanho--;
        return removido;
    }

    public Livro removerPosicao(int pos) {
        if (pos < 0 || pos >= tamanho)
            throw new IllegalArgumentException("Posição inválida.");

        if (pos == 0) return removerInicio();
        if (pos == tamanho - 1) return removerFim();

        NoDuplo atual = inicio;
        for (int i = 0; i < pos; i++)
            atual = atual.prox;

        atual.ant.prox = atual.prox;
        atual.prox.ant = atual.ant;

        tamanho--;

        return atual.livro;
    }

    public int verificarPosicao(String titulo) {
        NoDuplo atual = inicio;
        int pos = 0;

        while (atual != null) {
            if (atual.livro.getTitulo().equalsIgnoreCase(titulo))
                return pos;
            atual = atual.prox;
            pos++;
        }
        return -1;
    }

    public Livro pesquisar(String titulo) {
        NoDuplo atual = inicio;

        while (atual != null) {
            if (atual.livro.getTitulo().equalsIgnoreCase(titulo))
                return atual.livro;
            atual = atual.prox;
        }
        return null;
    }

    public void listar() {
        NoDuplo atual = inicio;

        while (atual != null) {
            System.out.println(atual.livro);
            atual = atual.prox;
        }
    }
}
