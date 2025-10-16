package com.example.tests;

import com.example.pages.BaseTest;
import com.example.pages.TextBoxPage;
import com.example.pages.UploadPage;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class FormUploadFlowTest extends BaseTest {

    @Test
    public void formWithUploadFlow() {
        TextBoxPage textBoxPage = new TextBoxPage(page);
        textBoxPage.navigate();
        textBoxPage.assertElementsVisible();
        String name = "Ghritika D";
        textBoxPage.fillForm(name, "ghritika@example.com", "Current address line", "Permanent address line");
        textBoxPage.assertSubmissionContainsName(name);

        UploadPage upload = new UploadPage(page);
        upload.navigate();
        upload.assertElementsVisible();

        String relativeFilePath = Paths.get("src","test","resources","testfiles","sample-upload.pdf").toAbsolutePath().toString();
        System.out.println("Uploading file from: " + relativeFilePath);
        upload.uploadFile(relativeFilePath);
        upload.assertUploadSuccess("sample-upload.pdf");
    }
}
