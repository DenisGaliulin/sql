package ru.netology.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private SelenideElement loginField = $("[data-test-id='login'] input");
    private SelenideElement passwordField = $("[data-test-id='password'] input");
    private SelenideElement loginButton = $("[data-test-id='action-login']");
    private SelenideElement codeField = $("[data-test-id='code'] input");
    private SelenideElement verifyButton = $("[data-test-id='action-verify']");

    public void login(String login, String password) {
        loginField.shouldBe(visible);
        loginField.setValue(login);
        passwordField.setValue(password);
        loginButton.click();
    }

    public void enterCode(String code) {
        codeField.shouldBe(visible);
        codeField.setValue(code);
        verifyButton.click();
    }
}