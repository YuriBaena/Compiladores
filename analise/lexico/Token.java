package analise.lexico;

import analise.lexico.TipoToken;

public class Token{

	private TipoToken tipo;
	private String lexema;
	private int linha;

	Token(TipoToken t, String l, int i){
		this.tipo = t;
		this.lexema = l;
		this.linha = i;
	}

	Token(TipoToken t, String l){
		this.tipo = t;
		this.lexema = l;
		this.linha = 0;
	}

	public TipoToken getTipo(){return this.tipo;}
	public String getLexema(){return this.lexema;}
	public int getLinha(){return this.linha;}

	public void setLinha(int linha){this.linha=linha;}

	@Override
	public String toString(){
		return this.tipo.getDescricao() + " - " + this.lexema;
	}

}