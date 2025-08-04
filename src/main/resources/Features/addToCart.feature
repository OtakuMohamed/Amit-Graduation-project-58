Feature: Add Products to Cart

  @regression
  Scenario: Add first product after login
    Given user is logged in
    When user adds the first product to the cart
    Then the first product should appear in the shopping cart
  @regression
  Scenario: Add two products after login
    Given user is logged in
    When user adds the first product to the cart
    And user adds the second product to the cart
    And user opens the cart
    Then user should see both products in the cart
    And user clicks on the checkout button
    And user enters checkout information
    And user clicks on finish button
    Then user should see order confirmation message

