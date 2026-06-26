Feature: validate the Home page functionality

  Background:
    Given I am on the login page

    Scenario: Validate the
      When I have entered a valid username
      And I have entered a valid password
      And I click on the login button
      Then User should be logged in successfully