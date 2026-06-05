Feature: Employee Login module
Scenario: verify Employee Login page functionality 
Given i open browser with url "http://localhost:3000"
Then i should see home page
And i click login page
When i enter emailid as "employee1@gmail.com"
And i enter password as "123456"
And i click login

