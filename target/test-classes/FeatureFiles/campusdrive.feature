Feature: CampusDrive module
Scenario: verify CampusDrive page functionality 
Given i open browser with url "http://localhost:3000"
Then i should see home page
And i click login page
When i enter emailid as "admin1@gmail.com"
And i enter password as "123456"
And i click login
Then i should see admin module
And i click on dashboard
Then it should redirect to company dashboard
And i click on CampusDrive
Then it should redirected to CampusDrive page
And i click on create drive button
When i enter drive title as "LionIX"
And i enter university name as "Osmania university"
And i enter role as "Software Tester"
And i enter venue as "Hyderabad"
And i enter date as "11-08-2026"
And i enter time as "10.00AM"
And i click on create drive Button
Then i should see campusDrive on the screen
And i click on add candidate button
And i enter full name as "uday"
And i enter email address as "uday@gmail.com"
And i enter phone number as "9876543210"
And i click add candidate buttonn
Then i should see candidate on display 
And i click on send button 
And i click delete icon
When i refresh the page
Then i shoud see  created drive 
Then i should see all drives
And i click on delete icon
And i refresh the page
Then i can not see deleted drive on screen 









