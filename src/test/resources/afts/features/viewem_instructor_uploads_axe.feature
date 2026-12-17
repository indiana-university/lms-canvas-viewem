@axe
Feature: Instructor uploads files to View'em
  The instructor should be able to upload a valid file to View'em. If the file is not a valid file, the instructor
  should receive a meaningful error message and be able to cancel out of the upload. If the file is valid, the
  instructor is able to Save the file.

  Background: As the instructor, add a new csv file
    Given I am logged in as "instructor1"
    And I enter the "viewem" site
    And I click "View'em" on the course menu

  Scenario: File with users not in current course
  If the instructor uploads a file containing users not currently in the course, a message should display for the skipped users (not currently in the course), and the instructor will be able to save the file and view the contents for the first valid user.
    When I click Upload CSV on the View'em page
    And I upload a file which contains "usernames not in the current course"
    Then the page should be axe clean within "#tool_content"
    And I enter a title for the file
    Then the page should be axe clean within "#tool_content"
    And I submit the file
    Then the page should be axe clean within "#tool_content"
    Then I expect to see the error message
    Then the page should be axe clean within "#tool_content"
    And the data for the first valid student will display
    Then the page should be axe clean within "#tool_content"
    And I click Save
    Then the page should be axe clean within "#tool_content"
    Then the file will display in the Worksheet list

  Scenario: File with usernames in mixed case
  If the instructor uploads a file with valid usernames in mixed case, he should be able to save the file and view the contents for the first user.
    When I click Upload CSV on the View'em page
    And I upload a file which contains "usernames in mixed case"
    Then the page should be axe clean within "#tool_content"
    And I enter a title for the file
    Then the page should be axe clean within "#tool_content"
    And I submit the file
    Then the page should be axe clean within "#tool_content"
    Then the data for the first valid student will display
    Then the page should be axe clean within "#tool_content"
    And I click Save
    Then the page should be axe clean within "#tool_content"
    Then the file will display in the Worksheet list


  Scenario: File with usernames which does not exist in Canvas
  If the instructor uploads a file containing user(s) which are not valid users in Canvas, a message should display for the skipped users (not a valid Canvas user), and the instructor will be able to save the file and view the contents for the first valid user.
    When I click Upload CSV on the View'em page
    And I upload a file which contains "usernames not in existing in Canvas"
    Then the page should be axe clean within "#tool_content"
    And I enter a title for the file
    Then the page should be axe clean within "#tool_content"
    And I submit the file
    Then the page should be axe clean within "#tool_content"
    Then I expect to see the error message
    Then the page should be axe clean within "#tool_content"
    And the data for the first valid student will display
    Then the page should be axe clean within "#tool_content"
    And I click Save
    Then the page should be axe clean within "#tool_content"
    Then the file will display in the Worksheet list

  Scenario: File with column name over 255 characters
  If the instructor uploads a file with a column name over 255 characters, a message should display and the instructor should be able to cancel out of the upload.
    When I click Upload CSV on the View'em page
    And I upload a file which contains "a column heading with more than 255 characters"
    Then the page should be axe clean within "#tool_content"
    And I enter a title for the file
    Then the page should be axe clean within "#tool_content"
    And I submit the file
    Then the page should be axe clean within "#tool_content"
    Then I expect to see the file error message
    Then the page should be axe clean within "#tool_content"
    And I cancel after the error
    Then the page should be axe clean within "#tool_content"
    And the main page displays
    Then the page should be axe clean within "#tool_content"

  Scenario: File with comment over 4000 characters
  If the instructor uploads a file with a comment over 4000 characters, a message should display and the instructor should be able to cancel out of the upload.
    When I click Upload CSV on the View'em page
    And I upload a file which contains "a comment over 4000 characters"
    Then the page should be axe clean within "#tool_content"
    And I enter a title for the file
    Then the page should be axe clean within "#tool_content"
    And I submit the file
    Then the page should be axe clean within "#tool_content"
    Then I expect to see the file error message
    Then the page should be axe clean within "#tool_content"
    And I cancel after the error
    Then the page should be axe clean within "#tool_content"
    And the main page displays
    Then the page should be axe clean within "#tool_content"

  Scenario: File with no usernames in first column
  If the instructor uploads a file with no usernames in the first column, an error message should display and the instructor should be able to cancel out of the upload.
    When I click Upload CSV on the View'em page
    And I upload a file which contains "no usernames in the first column"
    Then the page should be axe clean within "#tool_content"
    And I enter a title for the file
    Then the page should be axe clean within "#tool_content"
    And I submit the file
    Then the page should be axe clean within "#tool_content"
    Then I expect to see the file error message
    Then the page should be axe clean within "#tool_content"
    And I cancel after the error
    Then the page should be axe clean within "#tool_content"
    And the main page displays
    Then the page should be axe clean within "#tool_content"

  Scenario: File with one or more empty cells in first column between two legit usernames
  If the instructor uploads a file with empty cells between usernames in the first column, an error message should display and the instructor should be able to cancel out of the upload.
    When I click Upload CSV on the View'em page
    And I upload a file which contains "empty cells between usernames in the first column"
    Then the page should be axe clean within "#tool_content"
    And I enter a title for the file
    Then the page should be axe clean within "#tool_content"
    And I submit the file
    Then the page should be axe clean within "#tool_content"
    Then I expect to see the file error message
    Then the page should be axe clean within "#tool_content"
    And I cancel after the error
    Then the page should be axe clean within "#tool_content"
    And the main page displays
    Then the page should be axe clean within "#tool_content"