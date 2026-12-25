package br.com.dio.validator;

import br.com.dio.model.UserModel;
import br.com.dio.exception.ValidatorException;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class UserValidator {
    // Formato básico: algo@dominio.algo, sem espaços
    private static final Pattern EMAIL = Pattern.compile("[^@\\s]+@[^@\\s.]+(\\.[^@\\s.]+)+");

    private UserValidator() {
    }

    public static void verifyModel (final UserModel model) throws ValidatorException {
        if (stringIsBlank(model.getName()))
            throw new ValidatorException("Digite um nome válido");
        if (model.getName().length() <=1 )
            throw new ValidatorException("O nome deve ter mais de 1 caractere");
        if (stringIsBlank(model.getEmail()))
            throw new ValidatorException("Digite um email válido");
        if (!EMAIL.matcher(model.getEmail()).matches())
            throw new ValidatorException("Informe um email válido");
        if (model.getBirthday() == null || model.getBirthday().isAfter(LocalDate.now()))
            throw new ValidatorException("A data de nascimento não pode estar no futuro");
    }
    private static boolean stringIsBlank (final String value){
        return value == null || value.isBlank();
    }
}
