#include <iostream>

#include <string>
#include <vector>
#include <map>

using namespace std;

// Automato Finito para verificar se é um número (INTEIRO)
bool testaNumeroInteiro(string& sequencia, int depth, int& n){
	if(n <= depth) return true;
	bool resp;
	char in = sequencia[depth];
	if(depth == 0) resp = (((in == '+') || (in == '-')) && n > 1) || ((in <= '9') && (in >= '0'));
	else resp = ((in <= '9') && (in >= '0'));
	return resp && testaNumeroInteiro(sequencia, depth+1, n);
}

bool isInteger(string& sequencia){
	int n = sequencia.size();
	return testaNumeroInteiro(sequencia, 0, n);
}

// Automato Finito para verificar se é um número (REAL)
bool testaNumeroReal(string& sequencia, int depth, int& n, bool& ja_passou_ponto){
	if(n <= depth) return true;
	bool resp;
	char in = sequencia[depth];
	if(depth == 0) resp = (((in == '+') || (in == '-')) && n > 1) || ((in <= '9') && (in >= '0'));
	else{
		if(!ja_passou_ponto){
			resp = ((in <= '9') && (in >= '0')) || (in == '.');
			ja_passou_ponto = (in == '.');
		}
		else resp = ((in <= '9') && (in >= '0'));
	}
	return resp && testaNumeroReal(sequencia, depth+1, n, ja_passou_ponto);
}

bool isReal(string& sequencia){
	int n = sequencia.size();
	bool ponto = false;
	return testaNumeroReal(sequencia, 0, n, ponto);
}

bool isNumber(string& seq){
	return isInteger(seq) || isReal(seq);
}

// Automato Finito para verificar se é uma operação
/*
	Lista de opercações
		1.  +
		2.  -
		3.  *
		4.  /
		5.  %
		6.  =
		7.  +=
		8.  -=
		9.  *=
		10. /=
		11. !
		12. ||
		13. &&
*/
bool isOp(string& sequencia){
	bool resp=false;
	resp = resp || (sequencia=="+");
	resp = resp || (sequencia=="-");
	resp = resp || (sequencia=="*");
	resp = resp || (sequencia=="/");
	resp = resp || (sequencia=="%");
	resp = resp || (sequencia=="=");
	resp = resp || (sequencia=="+=");
	resp = resp || (sequencia=="-=");
	resp = resp || (sequencia=="*=");
	resp = resp || (sequencia=="/=");
	resp = resp || (sequencia=="!");
	resp = resp || (sequencia=="||");
	resp = resp || (sequencia=="&&");
	return resp;
}

bool isIdentifier(string& sequencia){
	return sequencia.size()>0 && ((sequencia[0]>='a' && sequencia[0]<='z') || (sequencia[0]>='A' && sequencia[0]<='Z'));
}

/*
	Tokens:
		1. Int
		2. Double
		3. Operacao
		4. Variavel
*/
bool tokenizer(vector<string> linha, map<string, int>& tokens){
	for(string in: linha){
		auto it = tokens.find(in);
		if(it == tokens.end()){
			if(isInteger(in)) tokens[in] = 1;
			else if(isReal(in)) tokens[in] = 2;
			else if(isOp(in)) tokens[in] = 3;
			else if(isIdentifier(in)) tokens[in] = 4;
			else{
				return false;

			}
		}
	}
	return true;
}

void imprimir(string key, int& val){
	switch(val){
		case 1:
			cout << key << " - Int\n";
			break;
		case 2:
			cout << key << " - Double\n";
			break;
		case 3:
			cout << key << " - Op\n";
			break;
		case 4:
			cout << key << " -  Var\n";
			break;
		default:
			cout << "ERROR\n";
	}
}

int main(){
	string atual;
	vector<string> in;
	map<string, int> tokens;
	while(cin >> atual){
		in.push_back(atual);
	}
	if(tokenizer(in, tokens)){
		for(auto [key, val]: tokens){
			imprimir(key, val);
		}
	}
	else cout << "ERROR\n";
	return 0;
}