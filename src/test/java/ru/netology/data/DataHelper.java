package ru.netology.data;

import java.util.Random;

public class DataHelper {

    public static class AuthInfo {
        private final String login;
        private final String password;
        public AuthInfo(String login, String password) {
            this.login = login;
            this.password = password;
        }
        public String getLogin() { return login; }
        public String getPassword() { return password; }
    }

    public static class VerificationCode {
        private final String code;
        public VerificationCode(String code) { this.code = code; }
        public String getCode() { return code; }
    }

    public static class CardInfo {
        private final String number;
        public CardInfo(String number) { this.number = number; }
        public String getNumber() { return number; }
        public String getLastDigits() { return number.substring(number.length() - 4); }
    }

    public static AuthInfo getAuthInfo() {
        // Случайный пароль: new AuthInfo("vasya", generateRandomPassword())
        // Но для ЭТОГО SUT нужен захардкоженный qwerty123 — иначе логин не пройдёт.
        return new AuthInfo("vasya", "qwerty123");
    }

    public static VerificationCode getVerificationCode() {
        return new VerificationCode("12345");
    }

    public static CardInfo getFirstCard()  { return new CardInfo("5559 0000 0000 0001"); }
    public static CardInfo getSecondCard() { return new CardInfo("5559 0000 0000 0002"); }

    public static String generateRandomPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder(10);
        for (int i = 0; i < 10; i++) sb.append(chars.charAt(rnd.nextInt(chars.length())));
        return sb.toString();
    }
}