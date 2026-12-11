# Analisador Léxico

Analisador léxico em Java baseado em autômatos finitos. Lê o código-fonte pela entrada padrão (stdin), separa o texto em tokens e imprime um token por linha.

No estado atual, o projeto reconhece os operadores de atribuição e comparação (`=`, `==`, `<`, `>`, `<=`, `>=`). Qualquer outro caractere é reportado como erro.

## Estrutura

```
analise/
└── lexico/
    ├── Main.java            # ponto de entrada; registra os autômatos e imprime os tokens
    ├── TokenScanner.java    # coordena a leitura e a escolha do autômato
    ├── InputHandler.java    # leitura de stdin caractere a caractere, com controle de linha
    ├── Automato.java        # interface que todo autômato implementa
    ├── Operacoes.java       # autômato de =, ==, <, >, <=, >=
    ├── StatusAutomato.java  # VALIDO, INVALIDO, EM_ANDAMENTO
    ├── Token.java           # tipo + lexema + linha
    └── TipoToken.java       # tipos de token (e sua descrição)
```

Os arquivos precisam ficar na pasta `analise/lexico/`, porque declaram `package analise.lexico;`.

## Como compilar e executar

A partir da pasta que contém `analise/`:

```bash
javac analise/lexico/*.java
java analise.lexico.Main < teste.in
```

Também dá para digitar a entrada direto no terminal (finalize com `Ctrl+D` no Linux/macOS ou `Ctrl+Z` + Enter no Windows):

```bash
java analise.lexico.Main
```

## Formato da saída

Cada token é impresso como `descrição - lexema`.

Entrada:

```
= =
<
>=a
```

Saída:

```
att - =
att - =
cmp - <
cmp - >=
error - a
```

## Tipos de token

| Tipo            | Descrição na saída | Reconhecido hoje? |
|-----------------|--------------------|-------------------|
| `ATRIBUIDOR`    | `att`              | sim (`=`)         |
| `COMPARADOR`    | `cmp`              | sim (`==`, `<`, `>`, `<=`, `>=`) |
| `IDENTIFICADOR` | `id`               | não               |
| `INTEIRO`       | `int`              | não               |
| `DECIMAL`       | `double`           | não               |
| `OPERADOR`      | `op`               | não               |
| `ERROR`         | `error`            | caractere não reconhecido por nenhum autômato |
| `EOF`           | `eof`              | marca o fim da entrada (não é impresso)       |

## Como funciona

1. `Main` cria a lista de autômatos (a ordem importa) e entrega ao `TokenScanner`.
2. A cada chamada de `nextToken()`, o `TokenScanner` reinicia todos os autômatos (`reset()`) e começa pelo primeiro.
3. Cada caractere é passado ao autômato atual por `padrao(atual, lexema)`, que retorna `true` se o caractere deve ser **devolvido** (não consumido) e `false` se deve ser consumido.
4. Depois de cada caractere, o scanner consulta `status()`:
   - `EM_ANDAMENTO`: consome o caractere e acrescenta ao lexema.
   - `VALIDO`: o autômato terminou; o scanner chama `gerarToken(linha)` e devolve o token.
   - `INVALIDO`: o autômato não reconhece o início do lexema; passa para o próximo autômato com o mesmo caractere.
5. Se todos os autômatos falham, o caractere é consumido e um token `ERROR` é devolvido. O programa continua a partir do próximo caractere.
6. Quando a entrada acaba e não há lexema em andamento, devolve `EOF`. Se houver um lexema pendente (por exemplo, o arquivo termina em `=`), o fim da entrada funciona como delimitador e o token é fechado normalmente.

### Detalhes de leitura

- Espaço, tab e quebra de linha só são ignorados quando não há lexema em andamento. Se houver, eles encerram o token (por isso `= =` gera dois tokens e não `==`).
- `InputHandler` mantém o `\n` no fim de cada linha, para que o fim de linha também separe tokens.
- O número da linha é guardado em cada `Token` (`getLinha()`), mas não aparece na saída padrão.

## Como adicionar um novo autômato

1. Crie uma classe que implemente `Automato`:
   - `padrao(char atual, String lexema)`: avance o estado interno; defina `status` como `VALIDO` (com o `token` criado) ou `INVALIDO`; retorne `true` se o caractere deve ser devolvido.
   - `status()`: retorna o status atual.
   - `gerarToken(int linha)`: define a linha no token e o retorna.
   - `reset()`: volta ao estado inicial, com status `EM_ANDAMENTO`.
2. Se o tipo de token ainda não existe, adicione em `TipoToken`.
3. Registre o autômato em `Main`, com `ats.add(new SeuAutomato());`. A ordem da lista define a prioridade.

## Limitações conhecidas

- **Sem backtracking.** Um autômato só deve retornar `INVALIDO` ao ver o **primeiro** caractere do lexema, como faz `Operacoes`. Se ele consumir caracteres e depois invalidar, esses caracteres são perdidos e o próximo autômato começa no meio do lexema. Isso vai importar ao adicionar identificadores e números (por exemplo, `1.` seguido de letra).
- **Primeiro autômato que casa vence.** Não há regra de "maior casamento" entre autômatos diferentes.
- **Apenas stdin.** Não há leitura direta de arquivo por argumento; use redirecionamento (`< arquivo`).
