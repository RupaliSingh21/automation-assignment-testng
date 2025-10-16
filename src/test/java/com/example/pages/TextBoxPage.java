package com.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;

import org.testng.Assert;

public class TextBoxPage {
    private final Page page;
    private final String url = "https://demoqa.com/text-box";
    private final Locator fullName;
    private final Locator email;
    private final Locator currentAddress;
    private final Locator permanentAddress;
    private final Locator submitButton;
    private final Locator outputName;

    public TextBoxPage(Page page) {
        this.page = page;
        fullName = page.locator("#userName");
        email = page.locator("#userEmail");
        currentAddress = page.locator("#currentAddress");
        permanentAddress = page.locator("#permanentAddress");
        submitButton = page.locator("#submit");
        outputName = page.locator("#name");
    }

    public void navigate() {
        page.navigate(url,new Page.NavigateOptions().setTimeout(60000).setWaitUntil(WaitUntilState.NETWORKIDLE));
    }

    public void assertElementsVisible() {
        Assert.assertTrue(fullName.isVisible());
        Assert.assertTrue(email.isVisible());
        Assert.assertTrue(currentAddress.isVisible());
        Assert.assertTrue(permanentAddress.isVisible());
        Assert.assertTrue(submitButton.isVisible());
    }

    public void fillForm(String name, String mail, String currentAddr, String permAddr) {
        fullName.fill(name);
        email.fill(mail);
        currentAddress.fill(currentAddr);
        permanentAddress.fill(permAddr);
        submitButton.scrollIntoViewIfNeeded();
        submitButton.click();
    }

    public void assertSubmissionContainsName(String name) {
        outputName.waitFor();
        Assert.assertTrue(outputName.innerText().contains(name));
    }
}
