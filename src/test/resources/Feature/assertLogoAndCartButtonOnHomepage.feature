Feature: Homepage Logo and Cart Button

  Scenario: Verify logo and cart button are displayed on the homepage

    Given I launch a browser
    And I enter application URL
    When I wait for 5 seconds
    Then I should see application logo and add to cart button
