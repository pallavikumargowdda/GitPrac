Feature: Cart

Scenario: User add product to cart 
Given user on home page
And user navigates to Login page
When user fill the <Username> and <Password> in login page
And user click on login button
When user click laptop tab
And click on one product and add that product to cart
Then product added pop up should be displayed
And Product sholud be displayed in cart page

Examples:
|Username|Password|
|Adhi    |123459  |
|Adheera |123457  |
|Agastya |123458  |