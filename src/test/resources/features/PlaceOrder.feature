Feature: Place Order 

#Background gets executed before each scenarios, this will be executed after before hooks
Background: User Login
Given User is on login Page
When User enters "standard_user" and "secret_sauce"
Then User should be on Home page

#Add item using ScenarioOutline
Scenario: Add Item to cart
Given User should be on Home page
When User add item to cart
Then Item must be added

#Delete with Parametreization / Data Table as Maps
Scenario: Delete an item
Given User should be on Home page
When User delete an item
When Should delete item from cart

Scenario: Checkout Order
Given User should be on Home page
When User do checkout
Then Should navigate to Checkout page