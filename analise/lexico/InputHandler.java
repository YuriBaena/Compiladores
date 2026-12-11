package analise.lexico;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class InputHandler{

    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private int index;
    private int tamanho;
    private int linha;
    private String conteudoLinha = "";
    private boolean terminou;
    
    InputHandler(){
        this.index=0;
        this.tamanho=0;
        this.linha=0;
        this.conteudoLinha="";
        this.terminou = false;
    }

    private boolean carregarLinha(){
        while(!terminou){
            String lida;
            try{
                lida = reader.readLine();
            }
            catch (IOException x){
                return false;
            }
            if(lida == null){
                terminou = true;
                return false;
            }
            this.linha++;
            // readLine() remove o '\n'; recoloca para separar tokens entre linhas
            this.conteudoLinha = lida + "\n";
            this.index=0;
            this.tamanho=this.conteudoLinha.length();
            return true;
        }
        return false;
    }

    public boolean tem_next_char(){
        if(this.index < this.tamanho) return true;
        else{
            return this.carregarLinha();
        }
    }

    public char next_char() {
        if (!tem_next_char()) {
            throw new IllegalStateException("Não há mais caracteres disponíveis.");
        }
        return this.conteudoLinha.charAt(this.index);
    }

    public void avancar(){
        this.index++;
    }

    public int linha_atual(){
        return this.linha;
    }

}