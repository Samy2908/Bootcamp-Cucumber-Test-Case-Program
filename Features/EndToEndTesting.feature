Feature: Checking login and logout functionalities of Swag Labs

Scenario: EndToEnd Testing Swag Labs Functionalities

  Given User opens Chrome browser
  When User enters URL in browser
  When User navigates to Home Page
  And User enters username and password in edit boxes
  And User clicks on Login button
  Then Swag Labs home page should be displayed
  Then User clicks on Sauce Labs Backpack item
  Then User clicks on Add to Cart button
  Then User clicks on Continue Shopping button
  And User clicks on Sauce Labs Bike Light item
  And User clicks on Add to Cart button for Bike Light
  And User clicks on Checkout button
  Then User quits Swag Labs application