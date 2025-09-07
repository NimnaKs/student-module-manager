package com.example.smm.util;

public class Validation {

    public static String requireNonBlank(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return input.trim();
    }

    public static String validateEmail(String email) {
        email = requireNonBlank(email, "Email");
        if (!email.matches("^[\\w.+\\-]+@[\\w\\-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        return email;
    }

    public static String validateCode(String code) {
        code = requireNonBlank(code, "Module code");
        if (!code.matches("^[A-Za-z0-9]{2,20}$")) {
            throw new IllegalArgumentException("Module code must be 2-20 alphanumeric chars");
        }
        return code.toUpperCase();
    }
}
