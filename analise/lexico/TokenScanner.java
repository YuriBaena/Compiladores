package analise.lexico;

import analise.lexico.Token;
import analise.lexico.TipoToken;
import analise.lexico.Automato;
import analise.lexico.StatusAutomato;
import java.util.ArrayList;

public class TokenScanner{

	private InputHandler in;
	private ArrayList<Automato> automatos;
	private int automato_atual;

	TokenScanner(ArrayList<Automato> a){
		this.in = new InputHandler();
		this.automatos = a;
		this.automato_atual = 0;
	}

	public Token nextToken(){
		for(Automato a : this.automatos) a.reset();
		this.automato_atual = 0;
		String lexema = "";
		while(true){
			boolean tem = in.tem_next_char();
			// no fim da entrada, usa '\n' como delimitador para fechar token pendente
			char atual = tem ? in.next_char() : '\n';
			if(lexema.isEmpty()){
				if(!tem) return new Token(TipoToken.EOF, "", in.linha_atual());
				if (atual == ' ' || atual == '\n' || atual == '\t' || atual == '\r') {
					this.in.avancar();
					continue;
				}
			}
			if(this.automato_atual >= this.automatos.size()){
				// nenhum autômato reconheceu: consome o caractere para não travar
				if(tem){
					this.in.avancar();
					lexema += atual;
				}
				return new Token(TipoToken.ERROR, lexema, in.linha_atual());
			}
			boolean devolver;
			devolver = this.automatos.get(this.automato_atual).padrao(atual, lexema);
			StatusAutomato st = this.automatos.get(this.automato_atual).status();
			switch(st){
				case VALIDO:
					if(!devolver && tem) this.in.avancar();
					return this.automatos.get(this.automato_atual).gerarToken(in.linha_atual());
				case INVALIDO:
					this.automato_atual++;
					break;
				case EM_ANDAMENTO:
					if(!tem) return new Token(TipoToken.ERROR, lexema, in.linha_atual());
					this.in.avancar();
					lexema += atual;
			}
		}
	}
}