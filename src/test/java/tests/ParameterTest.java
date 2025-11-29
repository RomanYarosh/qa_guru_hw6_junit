package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class ParameterTest {

    @BeforeAll
    static void configureEnv() {
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    @ValueSource(strings = {
            "First Name", "Last Name", "Age", "Email"
    })
    @ParameterizedTest(name = "Проверка заголовка {0} таблицы")
    @Tag("web")
    void checkTableHeaders(String headerName) {
        open("https://demoqa.com/webtables");
        $(".rt-thead").shouldHave(text(headerName));

    }

    @ParameterizedTest(name = "Проверка заполнения полей для {0}")
    @CsvSource({
            "Иван Иванов, ivan@test.ru, ул. Пушкина 1, ул. Колотушкина 2",
            "Петр Петров, petr@mail.com, Москва, Санкт-Петербург",
            "Anna, anna@test.com, Street 123, Street 456"
    })
    void testTextBoxForm(String fullName, String email, String currentAddress, String permanentAddress) {
        open("https://demoqa.com/text-box");

        $("#userName").setValue(fullName);
        $("#userEmail").setValue(email);
        $("#currentAddress").setValue(currentAddress);
        $("#permanentAddress").setValue(permanentAddress);
        $("#submit").click();

        $("#output").shouldBe(visible);
        $("#name").shouldHave(text(fullName));
        $("#email").shouldHave(text(email));
    }

    static Stream<String> searchQueries() {
        return Stream.of("Java", "Selenium", "JUnit", "Testing");
    }

    @ParameterizedTest(name = "Проверка поиска книги {0}")
    @MethodSource("searchQueries")
    void testSearch(String query) {
        open("https://demoqa.com/books");

        $("#searchBox").setValue(query);
        $(".rt-table").shouldBe(visible);
    }

}
