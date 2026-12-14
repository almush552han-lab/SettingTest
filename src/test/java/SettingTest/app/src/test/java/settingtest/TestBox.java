package settingtest;

import org.junit.jupiter.api.Test;
// import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
// import static com.codeborne.selenide.Selectors.byText;

public class TestBox {
    @Test
    void googleTest() {
        //App classUnderTest = new App();
        //assertNotNull(classUnderTest.getGreeting(), "app should have a greeting");
        open("https://demoqa.com/elements/");
        $("#item-0").click();
        $("#userName").setValue("Alpha");
        $("#userEmail").setValue("Alpha@mail.ru");
        $("#currentAddress").setValue("California");
        $("#permanentAddress").setValue("Oregon");
        $(".btn btn-primary").click();
    }
}
