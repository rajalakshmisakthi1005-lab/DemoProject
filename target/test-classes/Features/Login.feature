Feature: Sauce Demo Login

Background: 
Given I launch the browser
And I navigate to  "https://www.saucedemo.com/"

@smoke 
Scenario: Successful login with valid crendential
When I enter username "standard_user" and password "secret_sauce"
And I click login button
Then I should see the home page


@datatable
Scenario Outline: Login with multiple crendentials
When I enter username "<username>" and password "<password>"
And I click login button
Then I should see the "<result>"

Examples:  
          |username|password|result| 
          |standard_user|secret_sauce|home page|
          |locked_out_user|secret_sauce| error message|

