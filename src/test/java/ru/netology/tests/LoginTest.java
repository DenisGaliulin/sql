package ru.netology.tests;

import com.codeborne.selenide.Configuration;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import ru.netology.data.DataHelper;
import ru.netology.pages.LoginPage;
import ru.netology.utils.DbUtils;

import static com.codeborne.selenide.Selenide.open;

public class LoginTest {
    LoginPage loginPage = new LoginPage();

    @BeforeAll
    static void setupDriver() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = false;
        open("http://localhost:9999");
    }

    @Test
    void shouldLoginWithCodeFromDatabase() {
        DataHelper.AuthInfo user = DataHelper.getValidUser();

        loginPage.login(user.getLogin(), user.getPassword());

        String code = DbUtils.getVerificationCode();
        System.out.println("Код из БД: " + code);

        loginPage.enterCode(code);
    }
}
