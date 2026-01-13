Feature: Create User using AI

  Scenario: Generate user dynamically and create via API
    Given I generate a user JSON using AI
    When I send a POST request to "/users" endpoint
    Then the response status code should be 201
    And the response should contain the AI generated user name
