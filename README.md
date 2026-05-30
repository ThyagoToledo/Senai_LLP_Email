# Processador de E-mails Únicos - SENAI (LeetCode 929)

[![Java Version](https://img.shields.io/badge/Java-17%20%2F%2025-blue?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org)
[![Build Tool](https://img.shields.io/badge/Build-Maven-orange?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org)
[![Testing Framework](https://img.shields.io/badge/Test-JUnit%205-red?style=for-the-badge&logo=junit5&logoColor=white)](https://junit.org/junit5/)
[![Git Versioning](https://img.shields.io/badge/Git-Enabled-brightgreen?style=for-the-badge&logo=git&logoColor=white)](https://git-scm.com)

Sistema interativo desenvolvido em Java para solucionar e demonstrar de forma visual e explicada o problema clássico **LeetCode 929 - Unique Email Addresses**. A aplicação realiza o parsing de e-mails brutos, aplicando as regras de simplificação de nome local (ignorar pós `+` e remover `.`), detectando e-mails reais únicos e duplicados com rastreabilidade passo a passo.

---

## Atalhos de Navegação do Projeto

Para explorar o código-fonte facilmente, utilize os atalhos abaixo:

* **[Classe Principal (Main)](./src/main/java/br/com/senai/email/Main.java)**: Ponto de entrada da aplicação que inicializa a interface de usuário.
* **[Modelo de Domínio](./src/main/java/br/com/senai/email/model/ProcessedEmail.java)**: Contém o modelo que mapeia e armazena os metadados e o log de transformação de cada e-mail.
* **[Camada de Serviço](./src/main/java/br/com/senai/email/service/EmailService.java)**: Contém as regras de negócio de simplificação de strings e detecção de unicidade do LeetCode.
* **[Interface de Usuário](./src/main/java/br/com/senai/email/ui/ConsoleUI.java)**: Controla a exibição dos menus interativos, relatórios tabulares de e-mails e a rastreabilidade detalhada.
* **[Classe de Testes](./src/test/java/br/com/senai/email/service/EmailServiceTest.java)**: Suíte de testes automatizados JUnit 5 que cobre todos os cenários e casos limites (edge cases).

---

## Funcionalidades Principais

### 1. Entrada de Dados Flexível
* Permite inserir listas de e-mails em formato CSV (separados por vírgula) de uma vez só.
* Permite digitação um a um de forma sequencial no console CLI.

### 2. Casos de Teste do LeetCode Embutidos
* Execução direta dos exemplos oficiais do LeetCode para fins de validação rápida do algoritmo.

### 3. Rastreamento e Log de Transformação (Trace)
* Oferece a visualização da transformação aplicada passo a passo para cada endereço inserido (explicando exatamente em qual linha e etapa o ponto foi removido ou o sinal de mais foi ativado).

### 4. Relatório Tabular de Resultados
* Exibição estruturada em forma de tabela no console, listando o e-mail original, o e-mail destino consolidado e a classificação de status (ÚNICO, DUPLICADO ou INVÁLIDO).

---

## Como Executar o Projeto

Certifique-se de possuir a JDK 17 (ou superior) e o Maven instalados.

### Compilação e Testes Automatizados (JUnit 5)

Para executar a suíte de testes automatizados e validar o algoritmo contra todas as regras do LeetCode, execute:

```powershell
mvn test
```

### Execução da Aplicação

Para iniciar o console interativo do Processador de E-mails, execute:

```powershell
mvn compile exec:java
```

---

## Regras de E-mail Aplicadas (LeetCode 929)

1. **Separação por '@'**: Todo e-mail válido tem uma parte local e uma parte de domínio (ex: `local@dominio.com`). As regras a seguir aplicam-se **apenas** à parte local.
2. **Regra do sinal de mais '+'**: Tudo após o primeiro sinal de mais `+` no nome local é ignorado.
   * *Exemplo*: `test.email+alex@leetcode.com` -> vira `test.email@leetcode.com`.
3. **Regra do ponto '.'**: Todos os pontos `.` no nome local são removidos, fazendo com que as mensagens sejam encaminhadas para o mesmo endereço unificado.
   * *Exemplo*: `test.email@leetcode.com` -> vira `testemail@leetcode.com`.
4. **Combinação de Regras**: Ambas as regras podem ser combinadas ao mesmo tempo.
   * *Exemplo*: `m.y+name@email.com` -> vira `my@email.com`.
5. **Conservação do Domínio**: Os pontos e sinais de mais contidos na parte do domínio após o `@` **não** são alterados de forma alguma.

---

## Tecnologias e Paradigmas Utilizados

* **Programação Orientada a Objetos (POO)**: Encapsulamento de dados nas classes de modelo e isolamento de regras de negócios na camada de serviço.
* **Coleções Genéricas (HashSet)**: Utilização da estrutura de dados hash set para garantir a complexidade ideal de $O(1)$ na busca e detecção de duplicidade de e-mails, reduzindo a complexidade geral do processamento em lote.
* **Testes de Software Automatizados**: Implementação de TDD e testes de regressão utilizando o JUnit 5 para garantir alta confiabilidade das regras especificadas pelo LeetCode.
