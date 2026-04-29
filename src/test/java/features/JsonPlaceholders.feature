@placeholder
Feature: Validate JSONPlaceholder API

  Scenario: Get post details and validate response
    Given I hit the posts API
    Then I should get status code 200
    And I should verify post id is 1
    Then I should verify post title is "sunt aut facere repellat provident occaecati excepturi optio reprehenderit"