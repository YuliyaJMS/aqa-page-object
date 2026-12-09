package ru.netology.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataHelper;
import ru.netology.pages.DashboardPage;
import ru.netology.pages.LoginPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CardTransferTest {
    private DashboardPage dashboardPage;

    // Индексы карт в списке: 0 = first (0001), 1 = second (0002)
    private static final int SOURCE_INDEX = 0;
    private static final int TARGET_INDEX = 1;

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
        dashboardPage = new LoginPage()
                .validLogin(DataHelper.getAuthInfo())
                .validVerify(DataHelper.getVerificationCode());
    }

    @Test
    void shouldTransferBetweenOwnCards() {
        int sourceBefore = dashboardPage.getCardBalance(SOURCE_INDEX);
        int targetBefore = dashboardPage.getCardBalance(TARGET_INDEX);

        int amount = 1000;
        // «Пополнить» на получателе (index 1) → поле «Куда» заполнится само.
        // В «Откуда» вписываем полный номер источника.
        dashboardPage.selectCard(TARGET_INDEX)
                .transfer(String.valueOf(amount),
                        DataHelper.getFirstCard().getNumber());

        int sourceAfter = dashboardPage.getCardBalance(SOURCE_INDEX);
        int targetAfter = dashboardPage.getCardBalance(TARGET_INDEX);

        assertEquals(sourceBefore - amount, sourceAfter, "Списание с карты-источника");
        assertEquals(targetBefore + amount, targetAfter, "Зачисление на карту-получателя");
    }
}