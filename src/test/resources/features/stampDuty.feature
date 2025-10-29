Feature: Stamp Duty Calculator

  Scenario: Calculate duty for different vehicle types
    Given I navigate to the stamp duty calculator page
    When I click on "Check online"
    And I select "Yes" for passenger vehicle
    And I enter "5000" as the purchase price
    And I click "Refresh"
    And I select "No" for passenger vehicle
    And I enter "5000" as the purchase price
    And I click "Reset"
    And I select "Yes" for passenger vehicle
    And I enter "8000" as the purchase price
    And I click "Calculate"
    Then I should see the duty payable value
    And I click "Close"
