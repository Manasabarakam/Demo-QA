Feature: Add product in Amazon Website

Scenario:Successful product

Given user is on Amazon dashboard
When user searches for product
And add the product to cart
Then user should see the product in Cart 
