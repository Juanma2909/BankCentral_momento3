package bankcentral.domain.validations;

import java.util.function.Predicate;

public class ValidationRules {

    // IDs y números
    public static final Predicate<Integer> POSITIVE_NUMBER = value -> value > 0;
    public static final Predicate<Double>  POSITIVE_AMOUNT = value -> value > 0;

    // Texto
    public static final Predicate<String> MIN_LENGTH_3 = value -> value.length() >= 3;
    public static final Predicate<String> MIN_LENGTH_4 = value -> value.length() >= 4;
    public static final Predicate<String> NO_NUMBERS   = value -> value.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+");

    // Identificación: solo números, entre 7 y 12 dígitos
    public static final Predicate<String> VALID_IDENTIFICACION =
            value -> value.matches("\\d{7,12}");

    // Celular: 10 dígitos
    public static final Predicate<String> VALID_CELULAR =
            value -> value.matches("\\d{10}");

    // Contraseña: mínimo 4 caracteres
    public static final Predicate<String> VALID_CONTRASENA =
            value -> value.length() >= 4;

    // Usuario: sin espacios, mínimo 3 caracteres
    public static final Predicate<String> VALID_USUARIO =
            value -> value.length() >= 3 && !value.contains(" ");

    // Nombre válido: letras y mínimo 3 chars
    public static final Predicate<String> VALID_NOMBRE =
            MIN_LENGTH_3.and(NO_NUMBERS);

    // Cuotas válidas: entre 1 y 36
    public static final Predicate<Integer> VALID_CUOTAS =
            value -> value >= 1 && value <= 36;
}
