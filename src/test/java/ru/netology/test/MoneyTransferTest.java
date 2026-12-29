package ru.netology.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataHelper;
import ru.netology.page.DashboardPage;
import ru.netology.page.LoginPage;
import ru.netology.page.TransferPage;
import ru.netology.page.VerificationPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyTransferTest {

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
    }

    @Test
    void shouldTransferMoneyFromSecondToFirst() {
        LoginPage loginPage = new LoginPage();
        VerificationPage verificationPage = loginPage.validLogin(DataHelper.getAuthInfo());
        DashboardPage dashboard = verificationPage.validVerify(DataHelper.getCode());

        int amount = 100;
        int firstBalanceBefore = dashboard.getCardBalance(0);
        int secondBalanceBefore = dashboard.getCardBalance(1);

        dashboard.openTransferPage(0);
        TransferPage transferPage = new TransferPage();
        transferPage.transfer(amount, DataHelper.getSecondCardNumber());

        dashboard = new DashboardPage();
        int firstBalanceAfter = dashboard.getCardBalance(0);
        int secondBalanceAfter = dashboard.getCardBalance(1);

        assertEquals(firstBalanceBefore + amount, firstBalanceAfter);
        assertEquals(secondBalanceBefore - amount, secondBalanceAfter);
    }
}