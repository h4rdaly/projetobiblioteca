class NoDuplo {
    Livro livro;
    NoDuplo ant;
    NoDuplo prox;

    public NoDuplo(Livro livro) {
        this.livro = livro;
         this.prox = null;
        this.ant = null;
    }
}
