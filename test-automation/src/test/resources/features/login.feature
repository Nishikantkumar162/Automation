Feature: Login functionality testing

  Scenario: Valid login
    Given user opens the login page
    When user enters valid email and password
    Then login should be successful

  Scenario: Invalid login
    Given user opens the login page
    When user enters invalid password
    Then error message should be displayed

  Scenario: Boundary testing for password
    Given user opens the login page
    When user enters password less than 8 characters
    Then validation message should be shown