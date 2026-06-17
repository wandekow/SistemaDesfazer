import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

// Versao refatorada usando uma estrutura pronta do Java.
public class HistoricoAcoesComStack implements HistoricoAcoes {
    private final Stack<Acao> pilha;

    public HistoricoAcoesComStack() {
        this.pilha = new Stack<>();
    }

    @Override
    public void registrar(Acao acao) {
        pilha.push(acao);
    }

    @Override
    public Acao desfazer() {
        if (estaVazio()) {
            return null;
        }

        return pilha.pop();
    }

    @Override
    public Acao consultarUltima() {
        if (estaVazio()) {
            return null;
        }

        return pilha.peek();
    }

    @Override
    public boolean estaVazio() {
        return pilha.empty();
    }

    @Override
    public List<Acao> listar() {
        List<Acao> acoes = new ArrayList<>();

        for (int indice = pilha.size() - 1; indice >= 0; indice--) {
            acoes.add(pilha.get(indice));
        }

        return acoes;
    }

    @Override
    public String getNomeImplementacao() {
        return "Pilha pronta java.util.Stack";
    }
}
