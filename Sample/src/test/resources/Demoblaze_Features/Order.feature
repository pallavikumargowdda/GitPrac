Feature: Place Order

Scenario: User place an order from cart 
Given user on home page
And user navigates to Login page
When user fill the <Username> and <Password> in login page
And user click on login button
When user click laptop tab
And click on one product and add that product to cart
Given user navigates to cart page
When user click on place order button
And fill the required details
And click on purchase button
Then Thank you for your purchase message should be displayed

Examples:
|Username|Password|
|Adhi    |123459  |
|Adheera |123457  |
|Agastya |123458  |