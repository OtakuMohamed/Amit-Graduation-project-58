Feature: User Login

  @regression
  Scenario: Verify that user can login successfully with valid credentials
    Given user is on the login page
    When user enters valid username and password
    Then user should be redirected to the homepage

  @regression
  Scenario Outline: Login with invalid credentials
    Given user is on the login page
    When user enters "<username>" and "<password>"
    Then an error message should be displayed

    Examples:
      | username  | password    |
      |standard_user|           |
      |             |secret_sauce|
      |standard_user|test        |
      |test         |secret_sauce|
      |Otaku        |54656       |
