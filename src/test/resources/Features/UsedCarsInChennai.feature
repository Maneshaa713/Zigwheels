Feature: Zigwheels Automation
  @bikes
  Scenario: Validate Bikes page
    Given User navigates to zigwheels main page
    When User clicks on new bikes and selects upcoming Honda bikes
    Then Print all bike details with price less than 4 lakh

  @cars
  Scenario: Validate used cars page
    Given User navigates to used cars page
    When User navigates to used cars in Chennai
    Then Print all popular car models

  @invalid
  Scenario: Validate Login page
    Given user navigates to login page
    When User tries to login using Google
    Then Validate invalid email error message


