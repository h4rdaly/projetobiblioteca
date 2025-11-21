import java.util.LinkedList;
import java.util.Queue;

public class FilaLivros {
    private Queue<Livro> fila = new LinkedList<>();

    public void enqueue(Livro livro) {
        fila.add(livro);
    }

    public Livro dequeue() {
        return fila.isEmpty() ? null : fila.poll();
    }

    public void listar() {
        for (Livro l : fila)
            System.out.println(l);
    }
}
