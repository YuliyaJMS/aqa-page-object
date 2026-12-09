package ru.netology.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$$;

public class DashboardPage {

    // Эталонный селектор из подсказки: карточка = div внутри li.list__item
    private final ElementsCollection cards = $$(".list__item div");

    private final String balanceStart  = "баланс: ";
    private final String balanceFinish = " р.";

    public int getCardBalance(int index) {
        return extractBalance(cards.get(index).text());
    }

    public TransferPage selectCard(int index) {
        cards.get(index).$("button").click();
        return new TransferPage();
    }

    // Вырезаем сумму строго между маркерами — не съедаем цифры номера карты
    private int extractBalance(String text) {
        var start = text.indexOf(balanceStart);
        var finish = text.indexOf(balanceFinish);
        var value = text.substring(start + balanceStart.length(), finish);
        return Integer.parseInt(value);
    }
}
