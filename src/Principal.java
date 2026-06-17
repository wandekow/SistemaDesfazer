import java.util.Scanner;

// Classe principal com menu para simular o desfazer de acoes em um editor.
public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HistoricoAcoes historico = escolherImplementacao(scanner);
        int opcao;

        System.out.println("\nImplementacao selecionada: " + historico.getNomeImplementacao());

        do {
            exibirMenu();
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    adicionarAcao(scanner, historico);
                    break;
                case 2:
                    desfazerUltimaAcao(historico);
                    break;
                case 3:
                    listarAcoes(historico);
                    break;
                case 4:
                    mostrarUltimaAcao(historico);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static HistoricoAcoes escolherImplementacao(Scanner scanner) {
        System.out.println("===== Sistema de Desfazer de um Editor de Texto =====");
        System.out.println("1 - Versao sem estrutura pronta (pilha manual)");
        System.out.println("2 - Versao refatorada com estrutura pronta (java.util.Stack)");

        while (true) {
            int opcao = lerInteiro(scanner, "Escolha a implementacao: ");

            if (opcao == 1) {
                return new Pilha();
            }

            if (opcao == 2) {
                return new HistoricoAcoesComStack();
            }

            System.out.println("Opcao invalida. Tente novamente.");
        }
    }

    private static void exibirMenu() {
        System.out.println("\n===== Editor de Texto - Desfazer Acoes =====");
        System.out.println("1 - Adicionar acao");
        System.out.println("2 - Desfazer ultima acao");
        System.out.println("3 - Listar acoes");
        System.out.println("4 - Consultar ultima acao");
        System.out.println("0 - Sair");
    }

    private static void adicionarAcao(Scanner scanner, HistoricoAcoes historico) {
        TipoAcao tipo = escolherTipoAcao(scanner);

        System.out.print("Digite a descricao da acao: ");
        String descricao = scanner.nextLine();

        Acao novaAcao = new Acao(descricao, tipo);
        historico.registrar(novaAcao);

        System.out.println("Acao adicionada com sucesso.");
    }

    private static TipoAcao escolherTipoAcao(Scanner scanner) {
        System.out.println("\nTipos de acao:");
        for (TipoAcao tipo : TipoAcao.values()) {
            System.out.println(tipo.getOpcao() + " - " + tipo.getDescricao());
        }

        while (true) {
            int opcao = lerInteiro(scanner, "Escolha o tipo da acao: ");
            TipoAcao tipo = TipoAcao.porOpcao(opcao);

            if (tipo != null) {
                return tipo;
            }

            System.out.println("Tipo invalido. Tente novamente.");
        }
    }

    private static void desfazerUltimaAcao(HistoricoAcoes historico) {
        Acao acaoDesfeita = historico.desfazer();

        if (acaoDesfeita == null) {
            System.out.println("Nao ha acoes para desfazer.");
        } else {
            System.out.println("Acao desfeita:");
            System.out.println(acaoDesfeita);
        }
    }

    private static void listarAcoes(HistoricoAcoes historico) {
        System.out.println("\n===== Acoes registradas =====");
        if (historico.estaVazio()) {
            System.out.println("Nenhuma acao registrada.");
            return;
        }

        int posicao = 1;
        for (Acao acao : historico.listar()) {
            System.out.println(posicao + ". " + acao);
            posicao++;
        }
    }

    private static void mostrarUltimaAcao(HistoricoAcoes historico) {
        Acao ultimaAcao = historico.consultarUltima();

        if (ultimaAcao == null) {
            System.out.println("Nao ha acoes registradas.");
        } else {
            System.out.println("Ultima acao registrada:");
            System.out.println(ultimaAcao);
        }
    }

    // Le um numero inteiro sem quebrar o menu caso o usuario digite texto.
    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            if (scanner.hasNextInt()) {
                int numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            }

            System.out.println("Entrada invalida. Digite um numero.");
            scanner.nextLine();
        }
    }
}
