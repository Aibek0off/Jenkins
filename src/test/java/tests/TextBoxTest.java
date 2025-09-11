package tests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.testng.annotations.*;
import pages.TextBoxPage;
import static com.codeborne.selenide.Condition.*;

public class TextBoxTest extends BaseTest{
    private final TextBoxPage textBoxPage = new TextBoxPage();

//    @BeforeMethod(description = "open page")
//    public void openPage() {
//        textBoxPage.openPage();
//    }

    @Description
    @Test(description = "test")
    public void fillFormTest() {
        Allure.step("input text", () -> {
            textBoxPage.openPage()
                    .typeUserName("Aibek")
                    .typeUserEmail("aibek0off@gmail.com")
                    .typeCurrentAddress("Bishkek")
                    .typePermanentAddress("Kyrgyzstan")
                    .clickSubmit();
        });
        Allure.step("test text", () -> {
                    textBoxPage.getUserName().shouldHave(text("Aibek"));
                    textBoxPage.getUserEmail().shouldHave(text("aibek0off@gmail.com"));
                    textBoxPage.getCurrentAddress().shouldHave(text("Bishkek"));
                    textBoxPage.getPermanentAddress().shouldHave(text("Kyrgyzstan"));
                });
    }
}
