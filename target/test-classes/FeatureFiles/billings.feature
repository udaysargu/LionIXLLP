Feature: Billings module
Scenario: verify billings page functionality 
Given i open browser with url "http://localhost:3000"
Then i should see home page
And i click login page
When i enter emailid as "admin1@gmail.com"
And i enter password as "123456"
And i click login
Then i should see admin module
And i click on dashboard
Then it should redirect to company dashboard
And i click on Billing
Then it should redirected to Billing page
When i click on new invoice button
And i enter client name as "UdaySoftTech"
And i enter amount as "1,00,00,000"
And i enter due date as "05 june 2026"
And i select status as "Paid"
When i click on create invoice
Then i should see new incoice in Billing table
And i refresh the page
Then i should see the created invoice 
When i enter client name in serach bar as "Global Traders"
Then i should see the client on the screen
And i click on delete button
Then i should see no clients appear on screen
And i refresh the page
Then i can not see deleted incoice in Billing table




