Feature: Bitcoin API Test

  @bitcoin
  Scenario: Get GBP Bitcoin rate
    Given I call the Bitcoin API
    When I extract GBP rate
    Then I should print the GBP rate