# Projeto Calculadora — UI/UX

## 1. Descrição do Projeto

Este projeto consiste no desenvolvimento de uma calculadora simples utilizando a linguagem Java. A aplicação realiza operações matemáticas básicas entre dois números inteiros, apresentando o resultado por meio de métodos implementados em uma classe própria.

O projeto foi desenvolvido como parte da atividade avaliativa da disciplina de UI/UX, com foco na implementação, realização de testes funcionais, refatoração e documentação do código-fonte.

## 2. Objetivo da Atividade

O objetivo da atividade é aplicar conceitos de desenvolvimento de software por meio da implementação de uma calculadora e da realização de testes funcionais para verificar seu comportamento.

Além disso, a atividade busca exercitar técnicas de refatoração, melhoria da legibilidade do código, organização lógica, documentação técnica com JavaDoc e geração de documentação em formato HTML.

## 3. Tecnologias Utilizadas

- **Java:** linguagem utilizada no desenvolvimento da aplicação.
- **IntelliJ IDEA:** ambiente de desenvolvimento integrado (IDE).
- **Git:** ferramenta de controle de versão.
- **GitHub:** plataforma de hospedagem do repositório.
- **JavaDoc:** ferramenta utilizada para gerar a documentação HTML do projeto.

## 4. Operações Disponíveis

A calculadora implementa quatro operações matemáticas:

| Operação | Símbolo | Descrição |
|---|---|---|
| Adição | `+` | Soma dois números inteiros. |
| Subtração | `-` | Subtrai o segundo número do primeiro. |
| Multiplicação | `*` | Multiplica dois números inteiros. |
| Divisão | `/` | Divide o primeiro número pelo segundo, retornando um resultado decimal quando necessário. |

### Tratamento de erros

A aplicação também contempla situações inválidas:

- **Divisão por zero:** exibe uma mensagem de erro e retorna zero.
- **Operação inválida:** exibe uma mensagem de erro e retorna zero.

## 5. Estrutura do Projeto

```text
projeto_calculadora/
│
├── docs/
│   ├── index.html
│   └── ...
│
├── src/
│   └── calculadora/
│       ├── Calculadora.java
│       └── TesteCalculadora.java
│
├── .gitignore
└── README.md
```

A pasta `src` contém os arquivos-fonte da aplicação, enquanto `docs` contém a documentação HTML gerada pelo JavaDoc.

## 6. Testes Funcionais

Foram realizados testes para verificar o funcionamento das operações matemáticas e o tratamento de situações inválidas.

**Resultados dos testes:**

<!-- ADICIONAR PRINT DA EXECUÇÃO DOS TESTES AQUI -->

![Execução dos testes funcionais](prints/1-Testes.png)

## 7. Documentação JavaDoc

A documentação técnica foi gerada utilizando a ferramenta JavaDoc, contendo informações sobre a classe, seus métodos, parâmetros e valores de retorno.

O arquivo principal da documentação é `docs/index.html`.

<!-- ADICIONAR PRINT DA DOCUMENTAÇÃO JAVADOC AQUI -->

![Documentação JavaDoc](prints/2-Javadocs.png)
![Documentação JavaDocs Classe](prints/3-Javadocs-Classe.png)

## 8. Repositório

O código-fonte do projeto está disponível no GitHub:

[AF-UI_UX-Testes-Funcionais](https://github.com/Fukkyil/AF-UI_UX-Testes-Funcionais)

**Branch de refatoração:** `Refatoracao`
