@nightly

Feature: Users in different roles try to access View'em

  @quick_test
  Scenario: The co-instructor should have permission to add a new csv file
    Given I am logged in as "co-instructor8"
    And I enter the "viewem" site
    And I click "View'em" on the course menu
    Then I "should" see the button to add files

  Scenario: The librarian should have permission to add a new csv file
    Given I am logged in as "librarian7"
    And I enter the "viewem" site
    And I click "View'em" on the course menu
    Then I "should" see the button to add files

  Scenario: The designer should not have permission to add a new csv file
    Given I am logged in as "designer6"
    And I enter the "viewem" site
    And I click "View'em" on the course menu
    Then I should see a no worksheets message
    And I "should not" see the button to add files

  Scenario: The TA should not have permission to add a new csv file
    Given I am logged in as "TA5"
    And I enter the "viewem" site
    And I click "View'em" on the course menu
    Then I should see a no worksheets message
    And I "should not" see the button to add files

  Scenario: The student should not have permission to add a new csv file
    Given I am logged in as "student2"
    And I enter the "viewem" site
    And I click "View'em" on the course menu
    And I "should not" see the button to add files