package analise.lexico;

import analise.lexico.Token;
import analise.lexico.StatusAutomato;

public interface Automato{
	// para saber se usa ou devolve char
	public boolean padrao(char atual, String lexema);

	// para saber se já identificou um token
	public StatusAutomato status();

	public Token gerarToken(int linha_atual);

	// volta ao estado inicial para reconhecer um novo token
	public void reset();
}