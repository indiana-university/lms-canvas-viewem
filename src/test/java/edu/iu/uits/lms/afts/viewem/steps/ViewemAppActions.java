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
import edu.iu.uits.lms.afts.core.app.AppActions;
import edu.iu.uits.lms.afts.viewem.pages.ViewemPreviewPage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** The shared "I click Save" / "I expect to see the error message" steps, in View'em (app key {@value #APP}). */
@Component
@RequiredArgsConstructor
public class ViewemAppActions implements AppActions {

    public static final String APP = "viewem";

    private final ScenarioContext context;
    private final ViewemPreviewPage previewPage;

    @Override
    public String app() {
        return APP;
    }

    @Override
    public void clickSave() {
        previewPage.clickInTool(ViewemPreviewPage.SAVE);
    }

    @Override
    public void expectErrorMessage() {
        String expected = (String) context.get(ViewemSteps.ERROR_MSG);
        assertEquals(expected, previewPage.waitForTextInTool(ViewemPreviewPage.WARNING_MESSAGE, expected::equals));
    }
}
