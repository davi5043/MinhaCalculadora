# README — Calculadora Android

## Sobre o Projeto
Este projeto consiste em uma calculadora simples desenvolvida no Android Studio utilizando Java e ConstraintLayout.

O aplicativo realiza operações matemáticas básicas entre dois números.

---

## Funcionalidades
- Soma de números
- Subtração de números
- Multiplicação de números
- Divisão de números
- Exibição do resultado na tela
- Manipulação de eventos de clique

---

## Tecnologias Utilizadas
- Java
- Android Studio
- ConstraintLayout
- XML

---

## Estrutura do Projeto

| Pasta | Função |
|---|---|
| `java` | Arquivos Java |
| `res/layout` | Interfaces XML |

---

## Interface do Aplicativo

A tela possui:
- Dois campos para digitação dos números
- Quatro botões de operações
- Um `TextView` para exibir o resultado

---

## Funcionamento

O usuário:
1. Digita dois números
2. Escolhe a operação matemática
3. O resultado é exibido automaticamente

Exemplo:

```java
resultado = numero1 + numero2;
txtresultado.setText(String.valueOf(resultado));
