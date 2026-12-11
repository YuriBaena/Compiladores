package analise.lexico;

import analise.lexico.Token;
import analise.lexico.TipoToken;
import analise.lexico.Automato;
import analise.lexico.StatusAutomato;

public class Operacoes implements Automato{

	private int estado;
	private StatusAutomato status;
	private Token token;

	Operacoes(){
		this.estado = 0;
		this.status = StatusAutomato.EM_ANDAMENTO;
	}

	public boolean padrao(char atual, String lexema){
		switch(estado){
			case 0:
				switch(atual){
					case '=':
						this.estado=1;
						return false;
					case '>':
					case '<':
						this.estado=2;
						return false;
					default:
						this.status=StatusAutomato.INVALIDO;
						return true;
				}
			case 1:
				switch(atual){
					case '=':
						this.token=new Token(TipoToken.COMPARADOR, lexema+atual);
						this.status=StatusAutomato.VALIDO;
						return false;
					default:
						this.token=new Token(TipoToken.ATRIBUIDOR, lexema);
						this.status=StatusAutomato.VALIDO;
						return true;
				}
			case 2:
				switch(atual){
					case '=':
						this.token=new Token(TipoToken.COMPARADOR, lexema+atual);
						this.status=StatusAutomato.VALIDO;
						return false;
					default:
						this.token=new Token(TipoToken.COMPARADOR, lexema);
						this.status=StatusAutomato.VALIDO;
						return true;
				}
			default:
				//ERROR
				return true;
		}
	}

	public void reset(){
		this.estado = 0;
		this.status = StatusAutomato.EM_ANDAMENTO;
		this.token = null;
	}

	public StatusAutomato status(){return this.status;}

	public Token gerarToken(int linha){
		this.token.setLinha(linha);
		return this.token;
	}

}