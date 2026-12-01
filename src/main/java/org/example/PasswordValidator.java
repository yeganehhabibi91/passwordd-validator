package org.example;
import java.util.Set;
import java.util.Locale;

public class PasswordValidator {
    private static final Set<String> COMMON_PASSWORDS = Set.of(
            "password",
            "passwort1",
            "12345678",
            "aa345678"
    );


        public static boolean hasMinLength(String password, int min) {
            if (password != null && password.length() >= min ) {
                return true;
            }else
                return false;

        }

        public static boolean containsDigit(String password) {
            if (password == null) {
                return false;
            }
            for(int i= 0 ; i < password.length() ; i++) {
                if (Character.isDigit(password.charAt(i))) {
                    return true;
                }

            }return false;


        }

        public static boolean containsUpperAndLower(String password) {
            if (password == null) {
                return false;
            }

            boolean hasUppercase = false;
            boolean hasLowercase = false;

            for (int i = 0; i < password.length(); i++) {

                char character = password.charAt(i);

                if (Character.isUpperCase(character)) {
                    hasUppercase = true;
                }

                if (Character.isLowerCase(character)) {
                    hasLowercase = true;
                }
            }

            return hasUppercase && hasLowercase;
        }



        public static boolean isCommonPassword(String password) {

            if (password == null) {
                return false;
            }

            return COMMON_PASSWORDS.contains(password.trim().toLowerCase(Locale.ROOT));

        }

        public static boolean isValid(String password) {
            if (password == null) {
                return false;
            }
            return hasMinLength(password, 8)
                    && containsDigit(password)
                    && containsUpperAndLower(password)
                    && !isCommonPassword(password);

        }



}
