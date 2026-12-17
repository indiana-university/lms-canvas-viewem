package edu.iu.uits.lms.afts.viewem.steps;

/*-
 * #%L
 * lms-canvas-viewem
 * %%
 * Copyright (C) 2015 - 2026 Indiana University
 * %%
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted provided that the following conditions are met:
 * 
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 * 
 * 3. Neither the name of the Indiana University nor the names of its contributors
 *    may be used to endorse or promote products derived from this software without
 *    specific prior written permission.
 * 
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.
 * IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT,
 * INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING,
 * BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,
 * DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF
 * LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE
 * OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED
 * OF THE POSSIBILITY OF SUCH DAMAGE.
 * #L%
 */

import edu.iu.uits.lms.afts.core.ScenarioContext;
import edu.iu.uits.lms.afts.core.config.AftsProperties;
import edu.iu.uits.lms.afts.viewem.DataFiles;
import edu.iu.uits.lms.afts.viewem.pages.ViewemPage;
import edu.iu.uits.lms.afts.viewem.pages.ViewemPreviewPage;
import edu.iu.uits.lms.afts.viewem.pages.ViewemUploadPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** View'em steps. "I click Save" and "I expect to see the error message" are in {@link ViewemAppActions}. */
@Slf4j
public class ViewemSteps {

    /** ScenarioContext keys */
    public static final String TITLE = "viewem.title";
    public static final String ERROR_MSG = "viewem.errorMsg";

    public static final String VALID_FILE = "valid file";

    @Autowired
    private ScenarioContext context;
    @Autowired
    private AftsProperties aftsProperties;
    @Autowired
    private DataFiles dataFiles;
    @Autowired
    private ViewemPage viewemPage;
    @Autowired
    private ViewemUploadPage uploadPage;
    @Autowired
    private ViewemPreviewPage previewPage;

    @Then("I {string} see the button to add files")
    public void seeAddFilesButton(String should) {
        switch (should) {
            case "should" -> assertTrue(viewemPage.existsInTool(ViewemPage.CSV_BUTTON), "Upload CSV button should exist");
            case "should not" -> assertEquals(0, viewemPage.countInTool(ViewemPage.CSV_BUTTON), "Upload CSV button should not exist");
            default -> throw new IllegalArgumentException("Expected \"should\" or \"should not\" but got: " + should);
        }
    }

    @Then("I should see a no worksheets message")
    public void noWorksheetsMessage() {
        assertEquals(ViewemPage.NO_SHEETS_TEXT,
                viewemPage.waitForTextInTool(ViewemPage.NO_SHEETS, ViewemPage.NO_SHEETS_TEXT::equals));
    }

    @And("I click Upload CSV on the View'em page")
    public void clickUploadCsv() {
        viewemPage.clickInTool(ViewemPage.CSV_BUTTON);
        uploadPage.waitForTool(ViewemUploadPage.TITLE_FIELD);
    }

    /** Upload a fixture with a fresh title (the "valid file" happy path) */
    @When("I upload a {string}")
    public void uploadFile(String description) {
        DataFiles.DataFile file = dataFiles.byDescription(description);
        // Ruby used a per-run counter; a timestamp keeps titles unique across runs, so "newest file" checks are reliable
        String title = VALID_FILE.equals(description)
                ? "Valid upload " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                : file.title();
        context.save(TITLE, title);
        uploadPage.waitForTool(ViewemUploadPage.TITLE_FIELD);
        uploadPage.typeInTool(ViewemUploadPage.TITLE_FIELD, title);
        attach(file);
    }

    /** Upload a fixture whose problems the tool should report; the title is entered by a later step */
    @When("I upload a file which contains {string}")
    public void uploadFileWhichContains(String description) {
        DataFiles.DataFile file = dataFiles.byDescription(description);
        context.save(TITLE, file.title());
        context.save(ERROR_MSG, file.errorMessage());
        uploadPage.waitForTool(ViewemUploadPage.TITLE_FIELD);
        attach(file);
    }

    private void attach(DataFiles.DataFile file) {
        uploadPage.attachFile(dataFiles.absolutePath(file.fileName()));
        // Best effort: the upload page echoes the attached file name
        String status = uploadPage.waitForTextInTool(ViewemUploadPage.ATTACHMENT_STATUS, t -> t.contains(file.fileName()));
        if (status == null || !status.contains(file.fileName())) {
            log.info("Attachment status did not show {} (was: {})", file.fileName(), status);
        }
    }

    @And("I enter a title for the file")
    public void enterTitle() {
        uploadPage.typeInTool(ViewemUploadPage.TITLE_FIELD, (String) context.get(TITLE));
    }

    @And("I cancel after upload")
    public void cancelAfterUpload() {
        uploadPage.clickInTool(ViewemUploadPage.CANCEL);
    }

    @And("I cancel after the error")
    public void cancelAfterError() {
        uploadPage.clickInTool(ViewemUploadPage.CANCEL);
    }

    @And("I submit the file")
    public void submitFile() {
        uploadPage.clickInTool(ViewemUploadPage.SUBMIT);
    }

    @Then("the main page displays")
    public void mainPageDisplays() {
        viewemPage.waitForTool(ViewemPage.WORKSHEETS);
    }

    @Then("the data for the first valid student will display")
    public void firstStudentDisplays() {
        String expected = "Preview of first student: " + aftsProperties.getUsernameForRole("student2");
        previewPage.waitForTool(ViewemPreviewPage.FIRST_STUDENT);
        assertEquals(expected, previewPage.waitForTextInTool(ViewemPreviewPage.FIRST_STUDENT, expected::equals));
    }

    @And("I cancel after submit")
    public void cancelAfterSubmit() {
        previewPage.clickInTool(ViewemPreviewPage.CANCEL);
    }

    @And("I click Back")
    public void clickBack() {
        previewPage.clickInTool(ViewemPreviewPage.BACK);
    }

    @Then("I should be returned to the upload page")
    public void returnedToUploadPage() {
        uploadPage.waitForTool(ViewemUploadPage.TITLE_FIELD);
    }

    @And("I click Save & Publish")
    public void clickSaveAndPublish() {
        previewPage.clickInTool(ViewemPreviewPage.SAVE_PUBLISH);
    }

    @And("the file will display in the Worksheet list")
    public void fileInWorksheetList() {
        String title = (String) context.get(TITLE);
        viewemPage.waitForTool(ViewemPage.WORKSHEETS);
        assertEquals(title, viewemPage.waitForTextInTool(ViewemPage.FILE_TITLES, title::equals),
                "newest worksheet should be the one just saved");
    }

    @Then("I expect to see the file error message")
    public void fileErrorMessage() {
        String expected = (String) context.get(ERROR_MSG);
        assertEquals(expected, uploadPage.waitForTextInTool(ViewemUploadPage.ATTACHMENT_ERROR, expected::equals));
    }

    @And("I delete all worksheets")
    public void deleteAllWorksheets() {
        viewemPage.waitForTool(ViewemPage.WORKSHEETS);
        viewemPage.deleteAllWorksheets(100);
        assertEquals(0, viewemPage.countInTool(ViewemPage.ACTION_BUTTONS), "all worksheets should be deleted");
    }
}
