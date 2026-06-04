package bankcentral.domain.validations;

import java.time.LocalDate;

public class DateValidationRules {

    private DateValidationRules() {}

    // La fecha no puede ser futura
    public static void validateNotFuture(LocalDate date, String fieldName) {
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(fieldName + " no puede ser una fecha futura.");
        }
    }

    // La fecha no puede ser anterior a N días
    public static void validateNotOlderThan(LocalDate date, int days, String fieldName) {
        if (date.isBefore(LocalDate.now().minusDays(days))) {
            throw new IllegalArgumentException(
                fieldName + " no puede ser anterior a " + days + " días.");
        }
    }

    // La fecha debe estar dentro de un rango
    public static void validateRange(LocalDate date, LocalDate from, LocalDate to, String fieldName) {
        if (date.isBefore(from) || date.isAfter(to)) {
            throw new IllegalArgumentException(
                fieldName + " debe estar entre " + from + " y " + to + ".");
        }
    }
}
