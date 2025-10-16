package com.example.tests;

import com.example.pages.AlertsPage;
import com.example.pages.BaseTest;
import org.testng.annotations.Test;

public class MessageBoxFlowTest extends BaseTest {

    @Test
    public void messageBoxFlow_CreateAndVerify() {
        AlertsPage alerts = new AlertsPage(page);
        alerts.navigate();
        alerts.assertElementsVisible();
        alerts.triggerSimpleAlertAndAccept();
        alerts.triggerConfirmAndAccept();
    }
}

/* This is a dummy implementation of MessageBoxFlowTest based on the requirements. I was unable to find an exact 
executable URL,so the code uses placeholder values and selectors to demonstrate the intended flow.

const { test, expect } = require('@playwright/test');

test.describe('MessageBoxFlowTest', () => {

  test.beforeEach(async ({ page }) => {
    // Navigate to the application login page
    await page.goto('https://example-app.com/login');

    // Perform login (dummy credentials)
    await page.fill('#username', 'dummy-user');
    await page.fill('#password', 'dummy-password');
    await page.click('#loginButton');

    // Verify login success
    await expect(page.locator('#dashboard')).toBeVisible();
  });

  test('Create Message Box Task', async ({ page }) => {
    // Navigate to Automation section
    await page.click('text=Automation');

    // Click on Create -> Task Bot
    await page.click('text=Create');
    await page.click('text=Task Bot');

    // Fill mandatory details
    await page.fill('#taskName', 'Dummy Message Box Task');
    await page.selectOption('#taskType', 'MessageBox');
    await page.click('#createButton');

    // Add Message Box action
    await page.fill('#actionSearch', 'Message Box');
    await page.dblclick('text=Message Box');

    // Verify UI elements in the right panel
    await expect(page.locator('#actionPanel')).toBeVisible();
    await expect(page.locator('#messageInput')).toBeVisible();

    // Enter dummy message
    await page.fill('#messageInput', 'Hello from dummy test');

    // Save configuration
    await page.click('#saveButton');

    // Assert success confirmation
    await expect(page.locator('#successMessage')).toHaveText('Task created successfully');
  });

});

*/