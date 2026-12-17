# View'em AFTs

Cucumber features that drive View'em in a real browser, launched from the CQ-Viewem course on Canvas beta, using
the [lms-afts](https://github.com/indiana-university/lms-embedded-services/tree/main/afts) framework.
They were moved here from `ess-lms-canvas-afts_java`.

| What | Where |
|---|---|
| Features | `src/test/resources/afts/features` |
| Upload fixtures + expected errors | `src/test/resources/afts/data` (`file_list.csv`) |
| Settings (Canvas URL, browser, test users, course) | `src/test/resources/afts.yml` |
| Steps, pages, launch | `src/test/java/edu/iu/uits/lms/afts/viewem` |

They are not part of the normal build. You need:
- Firefox or Chrome on your machine (Selenium Manager downloads the driver, and the browser if missing), or a
  Selenium Grid with `-D afts.driver-mode=remote` (see "Local or remote browser" in the lms-afts README);
- a Vault token (for `afts.password`, the test users' shared password), or `afts.password` in
  `~/security/security.properties`.

```bash
mvn test -P afts
```

| Option | Purpose |
|---|---|
| `-D afts.browser=chrome` | Browser (default firefox) |
| `-D afts.headless=true` | Headless browser |
| `-D afts.driver-mode=remote` | Use the Selenium Grid at `afts.selenium-grid-url` (default `http://localhost:4444/wd/hub`) |
| `-D afts.base-url=URL` | Another Canvas instance |
| `-D cucumber.filter.tags=@axe` | Only matching scenarios. Default `@nightly` (set in `junit-platform.properties`); `@axe` = accessibility checks, `@quick_test` = one scenario, `"@nightly or @axe"` = everything |
| `-D cucumber.features=src/test/resources/afts/features/viewem_role_tests.feature:6` | One feature or scenario |

The report is written to `target/cucumber-reports/cucumber.html`. The "Instructor deletes all Worksheets" scenario
cleans up the worksheets the other scenarios create.
