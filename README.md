# 🚀 Java 26: Vector API (JEP 529) Demo

Fala gente, recentemente foi lançado a versão 26 do JAVA, e usando a VECTOR API (JEP 529) eu construí esse código em java usando SIMD (tecnologia simultânea) que lê vários dados de uma vez em vez de um de cada, nesse caso, um vetor (array unidimensional), e com o Java 26, ele dá o controle remoto direto dessas instruções sem sair do java, o código agrupa os dados de arrays em registradores de 256 bits, permitindo que a CPU processe 8 operações matemáticas em um único ciclo de clock. É a base de otimização para cargas de trabalho pesadas, como Machine Learning e processamento de imagens, como transformar uma imagem em preto e branco.

Usando Java puro, somente o maven pra gerenciar as depedências.

Este repositório demonstra o uso prático da **Vector API** (em estágio de incubação no Java 26).
O objetivo deste código é mostrar a diferença de performance e paradigma entre o processamento escalar tradicional e o processamento vetorial utilizando instruções **SIMD** (Single Instruction, Multiple Data) diretamente no processador.

## 🧠 O que este código faz?
Ele pega dois arrays de números inteiros e realiza a soma matemática deles de forma paralela nos registradores da CPU, agrupando e processando 8 números simultaneamente em um único ciclo de clock.

## 🛠️ Tecnologias Utilizadas
* **Java 26** (OpenJDK)
* **Maven** (Gerenciamento de dependências e build)
* **IntelliJ IDEA**

## ⚙️ Como executar este projeto

Como a Vector API é um recurso experimental, você precisa habilitar os módulos de incubação.

**Pré-requisitos:** Ter o JDK 26 instalado.

**Pelo Terminal (usando Maven):**
1. Clone o repositório.
2. Na raiz do projeto, execute:
```bash
mvn clean compile exec:java
