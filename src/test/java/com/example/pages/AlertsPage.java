package com.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;

import org.testng.Assert;

public class AlertsPage {
    private final Page page;
    private final String url = "https://demoqa.com/alerts";
    private final Locator btnAlert;
    private final Locator btnTimerAlert;
    private final Locator btnConfirm;
    private final Locator confirmResult;

    public AlertsPage(Page page) {
        this.page = page;
        btnAlert = page.locator("#alertButton");
        btnTimerAlert = page.locator("#timerAlertButton");
        btnConfirm = page.locator("#confirmButton");
        confirmResult = page.locator("#confirmResult");
    }

    public void navigate() {
        page.navigate(url, new Page.NavigateOptions().setTimeout(60000).setWaitUntil(WaitUntilState.NETWORKIDLE));
    }

    public void assertElementsVisible() {
        Assert.assertTrue(btnAlert.isVisible(), "Simple alert button should be visible");
        Assert.assertTrue(btnTimerAlert.isVisible(), "Timer alert button should be visible");
        Assert.assertTrue(btnConfirm.isVisible(), "Confirm button should be visible");
    }

    public void triggerSimpleAlertAndAccept() {
        page.onceDialog(dialog -> {
            System.out.println("Dialog message: " + dialog.message());
            dialog.accept();
        });
        btnAlert.click();
    }

    public void triggerConfirmAndAccept() {
        page.onceDialog(dialog -> {
            System.out.println("Confirm dialog message: " + dialog.message());
            dialog.accept();
        });
        btnConfirm.click();
        confirmResult.waitFor();
        Assert.assertTrue(confirmResult.innerText().toLowerCase().contains("ok") || confirmResult.innerText().length() > 0,
                "Confirm result should be present");
    }
}
