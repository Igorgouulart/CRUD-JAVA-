# Sistema de Cadastro de Usuários em Java

## 📌 Sobre o Projeto
Este projeto foi desenvolvido como prática de aprendizado em Java, com foco em conceitos fundamentais de desenvolvimento Back-end, organização de código e aplicação da programação orientada a objetos.

A aplicação funciona como um sistema de cadastro de usuários via terminal (console), permitindo realizar operações completas de CRUD:

- ✅ Cadastrar usuários
- ✅ Atualizar usuários
- ✅ Buscar usuário por ID
- ✅ Listar usuários
- ✅ Excluir usuários

O projeto foi estruturado utilizando separação de responsabilidades em camadas, tornando o código mais organizado, reutilizável e próximo de uma estrutura utilizada em aplicações reais.

---

# 🛠️ Tecnologias Utilizadas
- Java
- IntelliJ IDEA
- Programação Orientada a Objetos (POO)
- Collections (`ArrayList`)
- Tratamento de Exceções
- Estrutura em Pacotes

---

# 📂 Estrutura do Projeto

```bash
src/
 ├── br/com/dio/dao
 │    └── UserDAO.java
 │
 ├── br/com/dio/model
 │    └── UserModel.java
 │
 ├── br/com/dio/validator
 │    └── UserValidator.java
 │
 ├── br/com/dio/exception
 │    ├── CustomException.java
 │    ├── EmptyStorageException.java
 │    ├── UserNotFoundException.java
 │    └── ValidatorException.java
 │
 └── Main.java
```

---

# 🚀 O que foi desenvolvido

## 🔹 Sistema CRUD Completo
Implementei um sistema completo de gerenciamento de usuários utilizando operações CRUD:

| Operação | Descrição |
|---|---|
| Create | Cadastro de usuários |
| Read | Busca e listagem de usuários |
| Update | Atualização de dados |
| Delete | Remoção de usuários |

---

## 🔹 Modelagem de Dados
Criei a classe `UserModel`, responsável por representar os dados do usuário:

- ID
- Nome
- E-mail
- Data de nascimento

Além disso:

- Utilizei encapsulamento com atributos `private`
- Criei getters e setters
- Sobrescrevi `equals()`, `hashCode()` e `toString()`

---

## 🔹 Camada DAO
Implementei a classe `UserDAO`, responsável pelo gerenciamento dos dados em memória.

Nela foram desenvolvidas funcionalidades como:

- Salvamento de usuários
- Atualização
- Exclusão
- Busca por ID
- Listagem completa

Também utilizei:

- `ArrayList`
- Streams API
- Controle automático de IDs

---

## 🔹 Validação de Dados
Criei uma camada de validação para impedir dados inválidos no sistema.

Foram implementadas validações como:

- Nome vazio
- Nome muito curto
- E-mail inválido
- Campos obrigatórios

Isso ajudou a praticar:

- Regras de negócio
- Métodos utilitários
- Boas práticas de validação

---

## 🔹 Tratamento de Exceções
Implementei exceções personalizadas para tornar o sistema mais seguro e organizado.

Exceções criadas:

- `UserNotFoundException`
- `EmptyStorageException`
- `ValidatorException`
- `CustomException`

Com isso pratiquei:

- `try/catch`
- Criação de exceções customizadas
- Tratamento de erros
- Fluxo seguro da aplicação

---

## 🔹 Menu Interativo no Console
Desenvolvi um menu interativo utilizando `Scanner`, permitindo ao usuário navegar entre as funcionalidades do sistema.

O menu oferece:

```bash
1 - Cadastrar
2 - Atualizar
3 - Excluir
4 - Buscar por ID
5 - Listar usuários
6 - Sair
```

---

# 🎯 Conceitos Praticados
Durante o desenvolvimento deste projeto, pratiquei:

- Programação Orientada a Objetos
- Encapsulamento
- Organização em camadas
- Manipulação de listas
- Tratamento de exceções
- Validação de dados
- Estruturação de projetos Java
- Fluxo de aplicação via console

---

# 📈 Objetivo do Projeto
O principal objetivo deste projeto foi fortalecer minha base em Java Back-end, praticando conceitos fundamentais utilizados no desenvolvimento de sistemas reais.

Esse projeto também contribuiu para melhorar minha lógica de programação, organização de código e entendimento sobre arquitetura básica de aplicações.

---

# ▶️ Como Executar o Projeto

## 1️⃣ Clone o repositório

```bash
git clone <SEU_REPOSITORIO>
```

## 2️⃣ Abra no IntelliJ IDEA

Abra a pasta do projeto na IDE.

## 3️⃣ Execute o arquivo principal

```bash
Main.java
```

---

# 👨‍💻 Autor
## Igor Nogueira Goulart

📚 Estudante de Ciência da Computação  
💻 Focado em Desenvolvimento Back-end  
🚀 Estudando Java, Python, JavaScript e Banco de Dados

### 🔗 Contatos
- GitHub: [igorgouulart](https://github.com/Igorgouulart)
- LinkedIn: linkedin.com/in/[igorgouulart](https://www.linkedin.com/in/igor-nogueira-goulart-779962293/)

