public enum TipoAcao {
    DIGITAR_TEXTO(1, "Digitar texto"),
    APAGAR_TEXTO(2, "Apagar texto"),
    SUBSTITUIR_PALAVRAS(3, "Substituir palavras");

    private final int opcao;
    private final String descricao;

    TipoAcao(int opcao, String descricao) {
        this.opcao = opcao;
        this.descricao = descricao;
    }

    public int getOpcao() {
        return opcao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static TipoAcao porOpcao(int opcao) {
        for (TipoAcao tipo : values()) {
            if (tipo.opcao == opcao) {
                return tipo;
            }
        }

        return null;
    }
}
