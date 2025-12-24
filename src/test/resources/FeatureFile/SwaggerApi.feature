Feature: To work on swagger api application
  Scenario: To add a new pet to the store
    Given User needs to load the base url and Body
    When User needs to send the post request to add the pet to the store with endpoint "pet/addPet"
    Then User needs to verify the status code 200