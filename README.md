# CRUD de usuários em Java

Cadastro de usuários pelo terminal, feito em Java puro para praticar orientação a objetos, separação em camadas,
validação e exceções próprias. Os dados ficam em memória e se perdem ao fechar o programa.

Projeto de estudo, feito a partir de uma atividade da [DIO](https://www.dio.me/).

## Como executar

Precisa do JDK 17 ou mais novo.

```bash
git clone https://github.com/Igorgouulart/CRUD-JAVA-.git
cd CRUD-JAVA-
javac -encoding UTF-8 -d out -sourcepath src src/Main.java
java -cp out Main
```

## Exemplo

```text
1 - Cadastrar
2 - Atualizar
3 - Excluir
4 - Buscar por identificador
5 - Listar
6 - Sair
1
Digite o nome:
Ana Souza
Digite o e-mail:
ana@exemplo.com
Digite a data de nascimento (dd/MM/aaaa):
31/02/2001
Data inválida. Use o formato dd/MM/aaaa, por exemplo 25/03/2001.
25/03/2001
Usuário cadastrado: UserModel{id=1, name='Ana Souza', email='ana@exemplo.com', birthday=2001-03-25}
```

## O que ele faz

- Cadastra, atualiza, exclui, busca por identificador e lista usuários
- Recusa nome curto, e-mail fora do formato, data que não existe (como 31/02) e data de nascimento no futuro
- Pede o dado de novo quando a opção, o número ou a data são inválidos, sem encerrar o programa

## Estrutura

| Pasta ou arquivo | Responsabilidade |
| --- | --- |
| `Main.java` | Menu e leitura do terminal |
| `dao/` | Guarda e busca os usuários, em um `ArrayList` |
| `model/` | `UserModel` (dados do usuário) e `MenuOption` (opções do menu) |
| `validator/` | Regras de validação |
| `exception/` | Exceções próprias: usuário não encontrado, cadastro vazio e dados inválidos |

## Próximos passos

- Testes automatizados com JUnit
- Guardar os dados em um banco

## Autor

**Igor Nogueira Goulart** · [LinkedIn](https://www.linkedin.com/in/igor-nogueira-goulart-779962293/) ·
[GitHub](https://github.com/Igorgouulart)
