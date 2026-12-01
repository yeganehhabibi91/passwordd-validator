package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {
    @Test
    void shouldReturnFalseWhenPasswordHasSevenCharacters() {
        boolean result = PasswordValidator.hasMinLength("Abc1def", 8);
        assertFalse(result);

    }
    @Test
    void shouldReturnTrueWhenPasswordHasEightCharacters() {
        boolean result = PasswordValidator.hasMinLength("Abc1defa", 8);
        assertTrue(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordHasNineCharacters() {
        boolean result = PasswordValidator.hasMinLength("Abc123456", 8);

        assertTrue(result);

    }
    @Test
    void shouldReturnFalseWhenPasswordIsEmpty() {
        boolean result = PasswordValidator.hasMinLength("", 8);

        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordIsNull() {
        boolean result = PasswordValidator.hasMinLength(null, 8);

        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordHasNoDigit() {
        boolean result = PasswordValidator.containsDigit("Abcdefgh");

        assertFalse(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordHasOneDigit() {
        boolean result = PasswordValidator.containsDigit("A2cdefgh");

        assertTrue(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordHasMultipleDigits() {
        boolean result = PasswordValidator.containsDigit("Abc12345");
        assertTrue(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordContainsOnlyDigits() {
        boolean result = PasswordValidator.containsDigit("12345678");
        assertTrue(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordHasOnlyUppercaseLetters() {
        boolean result = PasswordValidator.containsUpperAndLower("ABCDEFGH");
        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordHasOnlyLowercaseLetters() {
        boolean result = PasswordValidator.containsUpperAndLower("abcdefgh");
        assertFalse(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordHasUppercaseAndLowercaseLetters() {
        boolean result = PasswordValidator.containsUpperAndLower("Abcdefgh");
        assertTrue(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordHasOneUppercaseAndOneLowercaseLetter() {
        boolean result = PasswordValidator.containsUpperAndLower("aB");
        assertTrue(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordIsCommon() {
        boolean result = PasswordValidator.isCommonPassword("password");
        assertTrue(result);
    }
    @Test
    void shouldReturnTrueWhenCommonPasswordHasDifferentCase() {
        boolean result = PasswordValidator.isCommonPassword("PASSWORD");
        assertTrue(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordIsNotCommon() {
        boolean result = PasswordValidator.isCommonPassword("Xy9kLm2p");
        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordIsNullForCommonPasswordCheck() {
        boolean result = PasswordValidator.isCommonPassword(null);
        assertFalse(result);
    }
    @Test
    void shouldReturnTrueWhenPasswordIsValid() {
        boolean result = PasswordValidator.isValid("Abcdef1g");
        assertTrue(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordIsTooShort() {
        boolean result = PasswordValidator.isValid("Abc1def");
        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordHasNoDigitInValidation() {
        boolean result = PasswordValidator.isValid("Abcdefgh");
        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordHasNoUppercaseLetter() {
        boolean result = PasswordValidator.isValid("abcdefg1");
        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordIsCommon() {
        boolean result = PasswordValidator.isValid("Passwort1");
        assertFalse(result);
    }
    @Test
    void shouldReturnFalseWhenPasswordIsNullForValidation() {
        boolean result = PasswordValidator.isValid(null);
        assertFalse(result);
    }


}