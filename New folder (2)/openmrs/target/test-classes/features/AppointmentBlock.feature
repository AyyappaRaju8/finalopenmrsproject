#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
Feature: Manage Appointment Blocks

  Background: User is Logged In and Navigated to Manage Provider Blocks Page
      Given the user is on the login page "https://o2.openmrs.org/openmrs/login.htm"
      When the user enters username "admin" and password "Admin123"
      And the user selects the location "Inpatient Ward"
      And the user clicks the login button
      Then the user should be logged in successfully
      When the user clicks on the "Appointment Scheduling" menu
      And the user navigates to the "Manage Provider Blocks" page
      Then the "Manage Provider Blocks" page should be displayed

	@Tag1
  Scenario: Navigate to the Manage Appointment Blocks page
      Given the user is on the "Manage Provider Blocks" page


  @Tag2
  Scenario: Verify calendar displays correct slots for specific services
    Given the user is on the "Manage Provider Blocks" page
    When the user clicks on "view all types"
    Then the calendar slots for the selected service should be displayed
    When the user selects the service "Neurology"
    Then the service "Neurology" should be selected
    When the user clicks the close button
    Then the dialog should close

  @Tag3
  Scenario: Create appointment block with valid time in Month tab
    Given the user is on the "Manage Provider Blocks" page
    When the user clicks on the "Months" tab
    And the user selects a present or future date on the calendar
    And the user selects the service "Neurology" and clicks the close button
    And the user selects a valid time slot with start time "9:10" and end time "11:20"
    And the user clicks the save button
    Then the appointment block should be created successfully

  @Tag4
  Scenario: Attempt to create appointment block with invalid time
    Given the user is on the "Manage Provider Blocks" page
    When the user clicks on the "Months" tab
    And the user selects a present or future date on the calendar
    And the user selects the service "Neurology" and clicks the close button
    And the user selects an invalid time slot with start time "10:10" and end time "12:20"
    Then the user should not be able to click the save button and the appointment block should not be created

  @Tag5
  Scenario: Attempt to create appointment block in the past
    Given the user is on the "Manage Provider Blocks" page
   # When the user clicks on "view all types"
  #  And the user selects the service "Neurology"
    And the user selects a date from the past "10-05-2025"
    Then the user should not be able to select the past date for booking

  #@Tag6
  #Scenario: Verify Month, Week, and Day tabs are clickable and display correct views
    #Given the user is on the "Manage Provider Blocks" page
    #When the user clicks on the "Months" tab
    #Then the calendar view should update to the month view
    #When the user clicks on the "Weeks" tab
    #Then the calendar view should update to the week view
    #When the user clicks on the "Days" tab
    #Then the calendar view should update to the day view
