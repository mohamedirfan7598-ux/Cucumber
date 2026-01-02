Feature: To validate the login functionality
Scenario Outline: To verify the login with valid username password credential


Given  User launch the browser and hit the url 
When  User enters "<username>" and "<password>"
Then  user click the login button 
And  verify the user navigate to the next search page successfully 

Examples:

|username|password|
|irfan960066|79HA97|
|irfan960066|irfan|
|irfan|79HA97|
