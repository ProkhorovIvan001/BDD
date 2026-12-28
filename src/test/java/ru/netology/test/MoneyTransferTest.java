package ru.netology.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.netology.data.DataGenerator;
import ru.netology.page.DashboardPage;
import ru.netology.page.TransferPage;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyTransferTest {

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        Configuration.browserCapabilities = options;

        open("http://localhost:9999");
        login();
    }

    private void login() {
        $("[data-test-id='login'] input").setValue("vasya");
        $("[data-test-id='password'] input").setValue("qwerty123");
        $("[data-test-id='action-login']").click();

        $("[data-test-id='code'] input").setValue("12345");
        $("[data-test-id='action-verify']").click();
    }

    @Test
    void shouldTransferMoneyFromSecondToFirst() {
        DashboardPage dashboard = new DashboardPage();
        int amount = 100;
        int firstBalanceBefore = dashboard.getCardBalance(0);
        int secondBalanceBefore = dashboard.getCardBalance(1);

        dashboard.openTransferPage(0);
        TransferPage transferPage = new TransferPage();
        transferPage.transfer(amount, DataGenerator.Registration.getSecondCardNumber());

        dashboard = new DashboardPage();
        int firstBalanceAfter = dashboard.getCardBalance(0);
        int secondBalanceAfter = dashboard.getCardBalance(1);

        assertEquals(firstBalanceBefore + amount, firstBalanceAfter);
        assertEquals(secondBalanceBefore - amount, secondBalanceAfter);
    }
}