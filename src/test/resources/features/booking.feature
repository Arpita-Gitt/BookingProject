Feature: Booking Automation

Scenario: Search hotel with date
  Given user opens booking site
  When user enters city "Delhi"
  And user selects dates
  And user selects adults
  And user clicks search
  Then results should display
