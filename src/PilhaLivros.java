import java.util.Stack;

public class PilhaLivros {
    private Stack<Livro> pilha = new Stack<>();

    public void push(Livro livro) {
        pilha.push(livro);
    }

    public Livro pop() {
        return pilha.isEmpty() ? null : pilha.pop();
    }

    public Livro topo() {
        return pilha.isEmpty() ? null : pilha.peek();
    }

    public void listar() {
        for (int i = pilha.size() - 1; i >= 0; i--)
            System.out.println(pilha.get(i));
    }
}

