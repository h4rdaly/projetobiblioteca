public class App {
    public static void main(String[] args) throws Exception {
        ListaEncadeada lista = new ListaEncadeada();

        lista.inserirInicio(new Livro("Amor, Teoricamente", "Ali Hazelwood", 2023));
        lista.inserirFim(new Livro("Doce Garota", "Stacye Caramelws", 2022));
        lista.inserirPosicao(new Livro("Diário de um Banana", "Jeff Kinney", 2007), 1);

        lista.listar();
        System.out.println("Posição: " + lista.verificarPosicao("Diário de um Banana"));
        System.out.println("Removido: " + lista.removerPosicao(1));
        lista.listar();
    }
}

