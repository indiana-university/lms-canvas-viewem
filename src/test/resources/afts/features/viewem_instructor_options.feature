@nightly
Feature: Instructor tries out all options in View'em
  The instructor should be able to upload a valid file to View'em and be able to Save, Save & Publish, Cancel and
  go Back a page. (The instructor should also be able to Edit, Delete, View, Download, Publish and Unpublish a
  sheet.)

  Background: As the instructor, add a new csv file
    Given I am logged in as "instructor1"
    And I enter the "viewem" site
    And I click "View'em" on the course menu

  Scenario: Instructor wants to cancel after upload
  If the instructor changes his mind after uploading a file, then he can Cancel and be returned to the main View'em
  page. The file will not have been added to the worksheets.
    When I click Upload CSV on the View'em page
    And I upload a "valid file"
    And I cancel after upload
    Then the main page displays

  Scenario: Instructor wants to cancel on the Preview page
  If the instructor changes his mind after submitting a file, then he can Cancel and be returned to the main View'em
  page. The file will not have been added to the worksheets.
    When I click Upload CSV on the View'em page
    And I upload a "valid file"
    And I submit the file
    Then the data for the first valid student will display
    When I cancel after submit
    Then the main page displays

  Scenario: Instructor wants to go back from the Preview page
  If the instructor wants to go back from the Preview page, the Upload page will display with the entered title. (The
  uploaded file is no longer attached, though.)
    When I click Upload CSV on the View'em page
    And I upload a "valid file"
    And I submit the file
    Then the data for the first valid student will display
    When I click Back
    Then I should be returned to the upload page

  Scenario: Instructor wants to Save the file (unpublished)
  If the instructor Saves the submitted file, it will display in the Worksheet list as unpublished.
    When I click Upload CSV on the View'em page
    And I upload a "valid file"
    And I submit the file
    Then the data for the first valid student will display
    And I click Save
    Then the main page displays
    And the file will display in the Worksheet list

  Scenario: Instructor wants to Save & Publish the file
  If the instructor Saves & Publishes the submitted file, it will display in the Worksheet list as published.
    When I click Upload CSV on the View'em page
    And I upload a "valid file"
    And I submit the file
    Then the data for the first valid student will display
    When I click Save & Publish
    Then the main page displays
    And the file will display in the Worksheet list

    Scenario: Instructor deletes all Worksheets to clean up the data
      Then I delete all worksheets




