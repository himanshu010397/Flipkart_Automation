Feature: To Validate the Flipkart Application

Background:

Given Launch the Flipkart Application
When Close the popup
Then It should Navigate to the homepage

@tc001 @Regression

Scenario: To Validate the Search Functionality

Given Enter the Text in the Search Field
When Click the search button
Then It should navigate to the search result page and display the relevent details
And Select Minimum and Maximum Amount
And Select the Brand
And Select the Ram
And Select the Battery Capacity
Then It should displayed the Filtered Result
Then Extract the result and print in console
Then Print the Third result and keep it in the console

@tc002 @Regression

Scenario: To Validate the Fashion Funcationality

Given User to move to the Fashion link and click
When Curson to move to the Kids link
And Move to Girls dress and click
And Click the price high to low link
Then It should display the relevent details and get the title