Feature: Sign up
As a new user we want to signup for an account

Scenario: Successful Sign up with credential
Given user on home page
And user navigates to Signup page
When user fill the <Username> and <Password> in signup page
And user click on sign up button
Then Sign up successful message popup should be displayed

Examples:
|Username|Password|
|Adhi    |123459  |
|Adheera |123457  |
|Agastya |123458  |