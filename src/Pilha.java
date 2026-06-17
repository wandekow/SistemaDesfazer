import java.util.ArrayList;
import java.util.List;

// Pilha implementada manualmente com encadeamento de nos.
public class Pilha implements HistoricoAcoes {
    private No topo;

    public Pilha() {
        this.topo = null;
    }

    // Adiciona uma nova acao no topo da pilha.
    public void push(Acao acao) {
        registrar(acao);
    }

    @Override
    public void registrar(Acao acao) {
        No novoNo = new No(acao);
        novoNo.proximo = topo;
        topo = novoNo;
    }

    // Remove e retorna a acao do topo da pilha.
    public Acao pop() {
        return desfazer();
    }

    @Override
    public Acao desfazer() {
        if (estaVazio()) {
            return null;
        }

        Acao acaoRemovida = topo.acao;
        topo = topo.proximo;
        return acaoRemovida;
    }

    // Retorna a acao do topo sem remover.
    public Acao topo() {
        return consultarUltima();
    }

    @Override
    public Acao consultarUltima() {
        if (estaVazio()) {
            return null;
        }

        return topo.acao;
    }

    // Verifica se nao existem acoes na pilha.
    @Override
    public boolean estaVazio() {
        return topo == null;
    }

    // Lista as acoes da mais recente para a mais antiga.
    public void imprimir() {
        if (estaVazio()) {
            System.out.println("Nenhuma acao registrada.");
            return;
        }

        int posicao = 1;
        for (Acao acao : listar()) {
            System.out.println(posicao + ". " + acao);
            posicao++;
        }
    }

    @Override
    public List<Acao> listar() {
        List<Acao> acoes = new ArrayList<>();
        No atual = topo;

        while (atual != null) {
            acoes.add(atual.acao);
            atual = atual.proximo;
        }

        return acoes;
    }

    @Override
    public String getNomeImplementacao() {
        return "Pilha manual com nos encadeados";
    }
}
