Feature: Login Functionality

    Scenario: User should be able to login with valid credentials

        Given I open a browser
        And I put application URL
        Then I click on the login button
        When I enter valid username and password
        And I click on the sign in button
        Then I should be logged in successfully