package ru.netology.data;

import lombok.Value;

public class DataHelper {

    public static AuthInfo getValidUser() {
        return new AuthInfo("vasya", "qwerty123");
    }

    @Value
    public static class AuthInfo {
        String login;
        String password;
    }
}