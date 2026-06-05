Feature: Employees module
Scenario: verify Employees page functionality 
Given i open browser with url "http://localhost:3000"
Then i should see home page
And i click login page
When i enter emailid as "admin1@gmail.com"
And i enter password as "123456"
And i click login
Then i should see admin module
And i click on dashboard
Then it should redirect to company dashboard
And i click on Employees
Then it should redirected to Employees page
And i enter employee name in search bar as "Meera Reddy"
Then i should see the employee on the screen


