package edu.iu.uits.lms.afts.viewem.pages;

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

import edu.iu.uits.lms.afts.canvas.pages.ToolPage;
import io.cucumber.spring.ScenarioScope;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

/** View'em main page: the worksheet list. */
@Component
@ScenarioScope
@Lazy
@Slf4j
public class ViewemPage extends ToolPage {

    public static final By TITLE = By.xpath("//h1[contains(@class, 'rvt-ts-26') and normalize-space(.)=\"View'em\"]");
    public static final By CSV_BUTTON = By.id("csv-button");
    public static final By WORKSHEETS = By.id("worksheets-title");
    public static final By NO_SHEETS = By.cssSelector("h3.rvt-ts-18");
    /** Worksheet titles, newest first */
    public static final By FILE_TITLES = By.cssSelector("a[class*='rvt-link-bold']");
    public static final By ACTION_BUTTONS = By.xpath("//button[contains(@class, 'action-button') and contains(normalize-space(.), 'Action')]");
    public static final By DELETE_BUTTON = By.xpath("//button[contains(@class, 'delete-worksheet') and contains(normalize-space(.), 'Delete')]");
    /** The first worksheet's Actions button, and the Delete item in that same dropdown */
    private static final String FIRST_DROPDOWN = "(//div[contains(@class, 'rvt-dropdown')][.//button[contains(@class, 'action-button')]])[1]";
    public static final By FIRST_ACTION_BUTTON = By.xpath(FIRST_DROPDOWN + "//button[contains(@class, 'action-button')]");
    public static final By FIRST_DELETE_BUTTON = By.xpath(FIRST_DROPDOWN + "//button[contains(@class, 'delete-worksheet')]");

    public static final String NO_SHEETS_TEXT = "There are no published worksheets for you to view.";

    public ViewemPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Delete every worksheet: open each Action menu, click Delete and accept the browser confirm dialog.
     * Gives up after {@code maxSheets} so a stuck delete can't loop forever.
     */
    public int deleteAllWorksheets(int maxSheets) {
        int deleted = 0;
        while (deleted < maxSheets) {
            int remaining = countInTool(ACTION_BUTTONS);
            if (remaining == 0) {
                break;
            }
            runInToolFrame(() -> {
                // Rivet ignores clicks before its dropdown script is ready, so confirm the menu opened
                clickUntil(FIRST_ACTION_BUTTON, d -> isDisplayed(FIRST_DELETE_BUTTON), "worksheet Actions menu");
                click(FIRST_DELETE_BUTTON);
                // The confirmation is a native browser dialog. Accept it before leaving the frame: any other
                // WebDriver command while it is open makes the browser dismiss it.
                waiter(timeout()).until(ExpectedConditions.alertIsPresent()).accept();
            });
            deleted++;
            int expected = remaining - 1;
            waitForTool(WORKSHEETS);
            if (waitForCountInTool(ACTION_BUTTONS, expected) != expected) {
                throw new IllegalStateException("Worksheet count did not drop to " + expected + " after deleting");
            }
        }
        log.info("Deleted {} View'em worksheet(s)", deleted);
        return deleted;
    }
}
