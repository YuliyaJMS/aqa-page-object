package ru.netology.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class TransferPage {
    private final SelenideElement amountField  = $("[data-test-id='amount'] input");
    private final SelenideElement fromField    = $("[data-test-id='from'] input");
    private final SelenideElement actionButton = $x("//button[contains(., 'Пополнить')]");

    // Поле "Куда" disabled и заполняется автоматически — НЕ трогаем.
    // Заполняем только "Сумма" и "Откуда" (полный номер карты-источника).
    public DashboardPage transfer(String amount, String fromCardNumber) {
        amountField.setValue(amount);
        fromField.setValue(fromCardNumber);
        actionButton.click();
        return new DashboardPage();
    }
}