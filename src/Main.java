import br.com.dio.dao.UserDAO;
import br.com.dio.exception.CustomException;
import br.com.dio.exception.EmptyStorageException;
import br.com.dio.exception.UserNotFoundException;
import br.com.dio.exception.ValidatorException;
import br.com.dio.model.MenuOption;
import br.com.dio.model.UserModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

import static br.com.dio.validator.UserValidator.verifyModel;

public class Main {
    // STRICT recusa datas que não existem, como 31/02
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final UserDAO dao = new UserDAO();
    private static final Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao cadastro de usuários!");
        while (true) {
            var option = requestOption();
            if (option == MenuOption.EXIT) {
                System.out.println("Até logo!");
                return;
            }
            try {
                execute(option);
            } catch (UserNotFoundException | EmptyStorageException | CustomException ex) {
                System.out.println(ex.getMessage());
            }
            System.out.println("==================");
        }
    }

    private static void execute(final MenuOption option) {
        switch (option) {
            case SAVE -> System.out.printf("Usuário cadastrado: %s%n", dao.save(requestUser(0)));
            case UPDATE -> {
                var id = requestId();
                dao.findById(id); // avisa que o id não existe antes de pedir os outros dados
                System.out.printf("Usuário atualizado: %s%n", dao.update(requestUser(id)));
            }
            case DELETE -> {
                dao.delete(requestId());
                System.out.println("Usuário excluído com sucesso!");
            }
            case FIND_BY_ID -> System.out.println(dao.findById(requestId()));
            case FIND_ALL -> {
                var users = dao.findAll();
                if (users.isEmpty()) {
                    System.out.println("Nenhum usuário cadastrado.");
                } else {
                    System.out.println("Usuários cadastrados:");
                    users.forEach(System.out::println);
                }
            }
            case EXIT -> { /* tratado no main */ }
        }
    }

    private static MenuOption requestOption() {
        System.out.println("Selecione a operação desejada:");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Atualizar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Buscar por identificador");
        System.out.println("5 - Listar");
        System.out.println("6 - Sair");
        var options = MenuOption.values();
        while (true) {
            var number = readNumber();
            if (number >= 1 && number <= options.length) {
                return options[(int) number - 1];
            }
            System.out.printf("Opção inválida. Digite um número de 1 a %d.%n", options.length);
        }
    }

    private static UserModel requestUser(final long id) {
        System.out.println("Digite o nome:");
        var name = readLine();
        System.out.println("Digite o e-mail:");
        var email = readLine();
        System.out.println("Digite a data de nascimento (dd/MM/aaaa):");
        var birthday = readDate();
        return validateInputs(id, name, email, birthday);
    }

    private static UserModel validateInputs(final long id, final String name,
                                            final String email, final LocalDate birthday) {
        var user = new UserModel(id, name, email, birthday);
        try {
            verifyModel(user);
            return user;
        } catch (ValidatorException ex) {
            throw new CustomException("O seu usuário contém erros: " + ex.getMessage(), ex);
        }
    }

    private static long requestId() {
        System.out.println("Informe o identificador do usuário:");
        return readNumber();
    }

    private static long readNumber() {
        while (true) {
            try {
                return Long.parseLong(readLine());
            } catch (NumberFormatException ex) {
                System.out.println("Digite apenas números.");
            }
        }
    }

    private static LocalDate readDate() {
        while (true) {
            try {
                return LocalDate.parse(readLine(), DATE_FORMAT);
            } catch (DateTimeParseException ex) {
                System.out.println("Data inválida. Use o formato dd/MM/aaaa, por exemplo 25/03/2001.");
            }
        }
    }

    /** Lê a linha inteira, para aceitar nomes com espaço. */
    private static String readLine() {
        if (!scan.hasNextLine()) {
            System.exit(0); // entrada encerrada (Ctrl+D)
        }
        return scan.nextLine().trim();
    }
}
