Feature: Login Functionality 
As a registered user login to application

Scenario: Successful Login with Valid credential
Given user on home page
And user navigates to Login page
When user fill the <Username> and <Password> in login page
And user click on login button
Then Welcome <Username> should be displayed in top-right side of the page

Examples:
|Username|Password|
|Adhi    |123459  |
|Adheera |123457  |
|Agastya |123458  |