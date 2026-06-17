import java.util.List;

public interface HistoricoAcoes {
    void registrar(Acao acao);

    Acao desfazer();

    Acao consultarUltima();

    boolean estaVazio();

    List<Acao> listar();

    String getNomeImplementacao();
}
