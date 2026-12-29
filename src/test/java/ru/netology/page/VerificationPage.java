package ru.netology.page;

import ru.netology.data.DataHelper;

import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    public DashboardPage validVerify(String code) {
        $("[data-test-id='code'] input").setValue(code);
        $("[data-test-id='action-verify']").click();
        return new DashboardPage();
    }
}