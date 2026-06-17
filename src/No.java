// No da pilha. Cada no guarda uma acao e aponta para o proximo no.
public class No {
    Acao acao;
    No proximo;

    public No(Acao acao) {
        this.acao = acao;
        this.proximo = null;
    }
}
