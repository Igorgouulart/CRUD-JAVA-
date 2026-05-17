package br.com.dio.validator;

import br.com.dio.model.UserModel;
import br.com.dio.exception.ValidatorException;

public class UserValidator {
    private UserValidator(){

    }
    public static void verifyModel (final UserModel model) throws ValidatorException {
        if (stringIsBlank(model.getName()))
            throw new ValidatorException("Digite um nome válido");
        if (model.getName().length() <=1 )
            throw new ValidatorException("O nome deve ter mais de 1 caractere");
        if (stringIsBlank(model.getEmail()))
            throw new ValidatorException("Digite um email válido");
        if ((!model.getEmail().contains("@")) || (!model.getEmail().contains(".")))
            throw new ValidatorException("Informe um email Válido");

    }
    private static boolean stringIsBlank (final String value){
        return value == null || value.isBlank();
    }
}
