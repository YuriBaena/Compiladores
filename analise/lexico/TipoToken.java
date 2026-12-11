package analise.lexico;

public enum TipoToken {
	IDENTIFICADOR("id"),
	INTEIRO("int"),
	DECIMAL("double"),
	COMPARADOR("cmp"),
	OPERADOR("op"),
	ATRIBUIDOR("att"),
	ERROR("error"),
	EOF("eof");

	private final String descricao;

    TipoToken(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}