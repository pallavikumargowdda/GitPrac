Feature: Register

Scenario: register to opencart application as new user

Given user on opencart home page
When user navigate to register page
And user enters the valid credential to required fields
And user checked the policy check box and click on continue
Then confirmation message is displayed
