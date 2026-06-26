Feature: Validate the Login functionality

#  As a user of this site
#  I wanted to login with my account

  Background:
    Given I am on the login page

  @Login @Regression @smoke
  Scenario: Validate successful login with valid credentials
#    Given Launch the browser
    When I have entered a valid username
    And I have entered a valid password
    And I click on the login button
    Then User should be logged in successfully

  @Test1
  Scenario Outline: Validate Unsuccessful login with invalid credentials
#    Given I am on the login page
    When I have entered invalid username as "<username>"
    And I have entered invalid password as "<password>"
    And I click on the login button
    Then I should see an error message indicating "<error_message>"

    Examples:
      | username | password | error_message       |
      | abc      | xyz      | Invalid credentials |
      | kiran    | pqr      | Invalid credentials |
      |          |          | Invalid credentials |
#      | Admin      | admin123      | Invalid credentials |
#      | Admin    | admin    | Invalid credentials |

