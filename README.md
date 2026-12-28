# Java-Tratamento-Excecoes

Projeto acadêmico em Java que demonstra o **tratamento de exceções** em uma divisão de dois números inteiros.

## Funcionalidades

- Lê o numerador e o denominador pelo teclado
- Mostra o resultado da divisão inteira
- Avisa quando há divisão por zero
- Avisa quando o valor digitado não é um número inteiro

## Conceitos aplicados

- **`try` / `catch`:** captura os erros sem encerrar o programa de forma inesperada
- **`ArithmeticException`:** divisão por zero
- **`InputMismatchException`:** entrada que não é um número inteiro
- **`finally`:** fecha o `Scanner` com ou sem erro

## Estrutura

```
src/material/excecao/
└── DivisaoComExcecoes.java   # Classe principal (main)
```

## Como executar

**Pelo NetBeans:** abra a pasta do projeto em *File > Open Project*, clique com o botão direito em `DivisaoComExcecoes.java` e escolha *Run File*.

**Pelo terminal** (com o JDK instalado), na pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/material/excecao/*.java
java -cp out material.excecao.DivisaoComExcecoes
```

## Exemplos

| Numerador | Denominador | Mensagem |
|-----------|-------------|----------|
| 10 | 2 | Resultado da divisão: 5 |
| 10 | 0 | Erro não é possível dividir por zero. |
| abc | (não é pedido) | Erro: você deve digitar apenas números inteiros. |

## Autor

[Kakaszz](https://github.com/Kakaszz)
