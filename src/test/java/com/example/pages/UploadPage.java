package com.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;

import java.nio.file.Paths;

public class UploadPage {
    private final Page page;
    private final String url = "https://demoqa.com/upload-download";
    private final Locator inputFile;
    private final Locator uploadedFilePath;

    public UploadPage(Page page) {
        this.page = page;
        inputFile = page.locator("#uploadFile");
        uploadedFilePath = page.locator("#uploadedFilePath");
    }

    public void navigate() {
        page.navigate(url);
    }

    public void assertElementsVisible() {
        Assert.assertTrue(inputFile.isVisible());
    }

    public void uploadFile(String filePath) {
        inputFile.setInputFiles(Paths.get(filePath));
    }

    public void assertUploadSuccess(String fileName) {
        uploadedFilePath.waitFor();
        Assert.assertTrue(uploadedFilePath.innerText().contains(fileName));
    }
}
