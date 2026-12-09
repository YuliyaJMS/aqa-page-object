package ru.netology.pages;

import com.codeborne.selenide.SelenideElement;
import ru.netology.data.DataHelper;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class VerificationPage {
    private final SelenideElement codeField    = $("[data-test-id='code'] input");
    private final SelenideElement actionButton = $x("//button[contains(., 'Продолжить')]");

    public DashboardPage validVerify(DataHelper.VerificationCode code) {
        codeField.setValue(code.getCode());
        actionButton.click();
        return new DashboardPage();
    }
}