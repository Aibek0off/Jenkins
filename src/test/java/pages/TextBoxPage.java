package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class TextBoxPage {
    private SelenideElement userName = $("#userName");
    private SelenideElement userEmail = $("#userEmail");
    private SelenideElement currentAddress = $("#currentAddress");
    private SelenideElement permanentAddress = $("#permanentAddress");
    private SelenideElement submit = $("#submit");
    private SelenideElement textName = $("#output #name");
    private SelenideElement textEmail = $("#output #email");
    private SelenideElement textCurrentAddress = $("#output #currentAddress");
    private SelenideElement textPermanentAddress = $("#output #permanentAddress");

    public TextBoxPage openPage() {
        open("https://demoqa.com/text-box");
        $("body").shouldBe(visible);
        return this;
    }

    public TextBoxPage typeUserName(String userNameText) {
        userName.shouldBe(visible).setValue(userNameText);
        return this;
    }

    public TextBoxPage typeUserEmail(String userEmailText) {
        userEmail.shouldBe(visible).setValue(userEmailText);
        return this;
    }

    public TextBoxPage typeCurrentAddress(String currentAddressText) {
        currentAddress.shouldBe(visible).setValue(currentAddressText);
        return this;
    }

    public TextBoxPage typePermanentAddress(String permanentAddressText) {
        permanentAddress.shouldBe(visible).setValue(permanentAddressText);
        return this;
    }

    public TextBoxPage clickSubmit() {
        submit.shouldBe(visible).click();
        return this;
    }

    public SelenideElement getUserName() {
        return textName.shouldBe(visible);
    }

    public SelenideElement getUserEmail() {
        return textEmail.shouldBe(visible);
    }

    public SelenideElement getCurrentAddress() {
        return textCurrentAddress.shouldBe(visible);
    }

    public SelenideElement getPermanentAddress() {
        return textPermanentAddress.shouldBe(visible);
    }
}

