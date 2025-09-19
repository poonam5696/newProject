    Feature: User Login Functionality
    
   Background: 
 	 Given User is on the login page
 	 
 
 @ValidCredentials
      Scenario: Successful Login with Valid Credentials
       
        When User enters "Admin" and "admin123"
        And Clicks on the Login button
        Then User should be redirected to the dashboard
        And Close browser
        
   @InvalidCredentials
   Scenario Outline: Login with invalid credentials
      
    When User enters "<username>" and "<password>"
    And Clicks on the Login button
    Then User should be able to see error message "<errorMessage>"
    And Close browser
  Examples:
  | username   | password  | errorMessage         |
  | Admin      | aaaaa     | Invalid credentials  |
  | admin$$    | admin123  | Invalid credentials  | 
  | abc123     | xyz$$     | Invalid credentials  |   		