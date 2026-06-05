Feature: Nottifications module
Scenario: verify Nottifications page functionality 
Given i open browser with url "http://localhost:3000"
Then i should see home page
And i click login page
When i enter emailid as "admin1@gmail.com"
And i enter password as "123456"
And i click login
Then i should see admin module
And i click on dashboard
Then it should redirect to company dashboard
And i click on Nottifications
Then it should redirected to Nottification page
When i click on mark all read button
And i click on x button
Then  i can not see the deleted nottification on screen
When i refresh the page
Then i can not see the deleted nottification on secreen
When i click on un read msgs
Then i should see unread msgs 
And i click on read button
And i click on delete x icon
Then i refresh the page
When i click on un read msgs
Then i can not see deleted unread msg
And i click on success msgs
Then i should see success msgs
And i click on success read button
And i click on deleete icon
Then i refresh the page
And i click on success msgs
Then i can not see the deleted success msg







