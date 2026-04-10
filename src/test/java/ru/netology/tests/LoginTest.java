package ru.netology.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.*;
import ru.netology.data.DataHelper;
import ru.netology.pages.DashboardPage;
import ru.netology.pages.LoginPage;
import ru.netology.pages.VerificationPage;
import ru.netology.utils.DbUtils;

import static com.codeborne.selenide.Selenide.open;

public class LoginTest {
    LoginPage loginPage = new LoginPage();
    VerificationPage verificationPage = new VerificationPage();
    DashboardPage dashboardPage = new DashboardPage();

    @BeforeAll
    static void setup() {
        Configuration.browser = "chrome";
    }

    @AfterAll
    static void teardown() {
        DbUtils.clearData();
    }

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
    }

    @Test
    void shouldLoginWithCodeFromDatabase() {
        DataHelper.AuthInfo user = DataHelper.getValidUser();

        loginPage.login(user.getLogin(), user.getPassword());

        String code = DbUtils.getVerificationCode();
        Assertions.assertNotNull(code);

        verificationPage.enterCode(code);

        dashboardPage.checkHeading("  Личный кабинет");
    }
}