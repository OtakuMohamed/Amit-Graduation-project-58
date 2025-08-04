Feature: Checkout Info Validation
  @regression
  Scenario Outline: Validate checkout form with different data sets
    Given user is on the login page
    When user logs in with valid credentials
    And user adds a product to the cart
    And user proceeds to checkout
    And user fills in checkout info with "<firstName>", "<lastName>", "<postalCode>"
    Then the user should "<result>"

    Examples:
      | firstName | lastName | postalCode | result               |
      | Mohamed   |          |            | show error message   |
      |           | Otaku    | 12345      | show error message   |
      | Mohamed   |          | 12345      | show error message   |
      | Mohamed   | Otaku    |            | show error message   |
      |           |          |            | show error message   |