import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Representa uma acao realizada no editor de texto.
public class Acao {
    private final String descricao;
    private final LocalDateTime horario;
    private final TipoAcao tipo;

    public Acao(String descricao, TipoAcao tipo) {
        this.descricao = descricao;
        this.tipo = tipo;
        this.horario = LocalDateTime.now();
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public TipoAcao getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return "Tipo: " + tipo.getDescricao()
                + " | Descricao: " + descricao
                + " | Horario: " + horario.format(formato);
    }
}
