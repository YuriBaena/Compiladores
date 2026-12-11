package analise.lexico;

import java.util.ArrayList;

import analise.lexico.Automato;
import analise.lexico.Operacoes;
import analise.lexico.TokenScanner;
import analise.lexico.Token;
import analise.lexico.TipoToken;

public class Main{
	public static void main(String args[]){
		ArrayList<Automato> ats = new ArrayList<>();
		ats.add(new Operacoes());
		TokenScanner ts = new TokenScanner(ats);
		Token atual = ts.nextToken();
		while(atual.getTipo() != TipoToken.EOF){
			System.out.println(atual);
			atual = ts.nextToken();
		}
	}
}