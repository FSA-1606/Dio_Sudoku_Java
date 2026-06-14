# Java Sudoku Master - MVC & Swing UI

Este projeto é uma implementação interativa e modular do clássico jogo Sudoku, desenvolvida em Java.
O projeto foi criado utilizando o padrão de arquitetura MVC (Model-View-Controller), separando completamente a lógica de validação matemática da interface de exibição.

Como diferencial para o portfólio, o projeto possui dois modos de inicialização: o modo de compatibilidade (via argumentos de terminal padronizados da DIO) e o Modo Interativo Automático, que carrega um desafio completo com mais de 50 espaços em branco para o usuário jogar diretamente na interface gráfica.

---

## Funcionalidades e Diferenciais

*   Arquitetura MVC:Divisão clara de responsabilidades, facilitando a manutenção e expansão do código.
*   Interface Gráfica Nativa (Java Swing):Renderização de uma grade interativa $9 \times 9$ com realce visual.
*   Modo Automático (Zero Config):Se nenhum argumento for passado no terminal, o jogo inicia um desafio real de nível médio automaticamente.
*   Trava de Segurança:Células nativas do desafio são bloqueadas para edição (ficam em cinza claro) e protegidas contra alterações.
*   Validação em Tempo Real (DocumentListener):O jogo captura cada dígito inserido, limpa automaticamente letras ou números inválidos e verifica as condições de vitória instantaneamente a cada jogada.

---

## Estrutura do Repositório


📂 Dio_Projeto_Sudoku
├── 📄 .gitignore        # Bloqueia arquivos temporários e binários compilados (.class)
├── 📄 README.md         # Documentação técnica do projeto
└── 📂 src
    ├── 📂 model
    │   ├── 📄 Board.java      # Model: Matriz 9x9, regras do Sudoku e checagem de vitória
    │   └── 📄 Board.class     # Binário do modelo
    ├── 📂 view
    │   ├── 📄 BoardView.java  # View: Renderização em modo texto (Console/Terminal)
    │   ├── 📄 SudokuFrame.java# View: Interface gráfica interativa construída em Swing
    │   └── 📄 SudokuFrame$1.class
    ├── 📄 Main.java          # Controller: Fluxo principal, tratamento de entradas e inicializador
    └── 📄 Main.class         # Binário principal

Como Compilar e Executar o Projeto
Abra o terminal (PowerShell, Prompt de Comando ou Git Bash) no diretório raiz do projeto (D:\Dio_Projeto_Sudoku) e siga as instruções abaixo:

1. Compilação Completa
Para compilar todas as classes do projeto de forma unificada, execute:

Bash
javac src/model/Board.java src/view/SudokuFrame.java src/Main.java
2. Execução
Opção A: Modo Interativo Automático (Recomendado)
Inicia o jogo instantaneamente carregando um desafio completo e dinâmico diretamente na interface de janelas:

Bash
java -cp src Main
Opção B: Modo de Compatibilidade (Argumentos Oficiais da DIO)
Inicia o jogo utilizando a cadeia de caracteres fornecida pela plataforma para montar o cenário específico de testes (X,Y;Valor,Fixo):

Bash
java -cp src Main "0,0;4,false 1,0;7,false 2,0;9,true 3,0;5,false 4,0;8,true 5,0;6,true 6,0;2,true 7,0;3,false 8,0;1,false 0,1;1,false 1,1;3,true 2,1;5,false 3,1;4,false 4,1;7,true 5,1;2,false 6,1;8,false 7,1;9,true 8,1;6,true 0,2;2,false 1,2;6,true 2,2;8,false 3,2;9,false 4,2;1,true 5,2;3,false 6,2;7,false 7,2;4,false 8,2;5,true 0,3;5,true 1,3;1,false 2,3;3,true 3,3;7,false 4,3;6,false 5,3;4,false 6,3;9,false 7,3;8,true 8,3;2,false 0,4;8,false 1,4;9,true 2,4;7,false 3,4;1,true 4,4;2,true 5,4;5,true 6,4;3,false 7,4;6,true 8,4;4,false 0,5;6,false 1,5;4,true 2,5;2,false 3,5;3,false 4,5;9,false 5,5;8,false 6,5;1,true 7,5;5,false 8,5;7,true 0,6;7,true 1,6;5,false 2,6;4,false 3,6;2,false 4,6;3,true 5,6;9,false 6,6;6,false 7,6;1,true 8,6;8,false 0,7;9,true 1,7;8,true 2,7;1,false 3,7;6,false 4,7;4,true 5,7;7,false 6,7;5,false 7,7;2,true 8,7;3,false 0,8;3,false 1,8;2,false 2,8;6,true 3,8;8,true 4,8;5,true 5,8;1,false 6,8;4,true 7,8;7,false 8,8;9,false"
Manual de Jogabilidade
Modo Interface Gráfica (UI)
Identificação: As células pintadas em Cinza Claro representam as pistas iniciais fixas. Elas são travadas contra edições. As células em Branco estão totalmente livres.

Entrada de Dados: Clique em qualquer quadrante livre e insira um número de 1 a 9.

Tratamento de Erros: Se você tentar digitar uma letra, um caractere especial ou um número inválido, o sistema interceptará a ação e limpará o campo automaticamente para proteger o fluxo de execução.

Condição de Vitória: O motor matemático valida o tabuleiro após cada digitação. Quando todas as linhas, colunas e subgrades 3×3 contiverem os números de 1 a 9 sem nenhuma duplicidade, uma caixa de diálogo informativa (JOptionPane) emergirá na tela celebrando a conclusão do desafio.

Modo Console (Histórico/Terminal)
As jogadas devem ser submetidas via linha de comando respeitando estritamente o formato padrão: Coluna Linha Valor (Exemplo: 0 2 5).

Para apagar ou resetar um valor inserido incorretamente por você, atribua o número 0 à coordenada correspondente.

Digite a palavra sair a qualquer momento para abortar o loop e encerrar o jogo de forma limpa.

Tecnologias e Ferramentas Empregadas
Linguagem de Programação: Java (java 26.0.1 2026-04-21)

Bibliotecas de Interface: Java Swing & Java AWT (Frameworks gráficos nativos)

Editor de Código Utilizado: Visual Studio Code (VS Code) com o pacote Extension Pack for Java

Sistema de Controle de Versão: Git integrado ao ecossistema GitHub
Desenvolvido por: Fernando Andrade
