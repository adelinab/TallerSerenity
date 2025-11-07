Feature: CRUD Item

  Scenario: Create an item
    Given Grupo1 is a user on todo.ly
    When he creates an item with "itemG1T5"
    Then he should see the item "itemG1T5"

  Scenario: Update an item
    Given Grupo1 is a user on todo.ly
    When he updates an item with "itemG1T5Updated"
    Then he should see the item "itemG1T5Updated"

  Scenario: Read the created item
    Given Grupo1 is a user on todo.ly
    When he gets the item that was last updated
    Then he should see the item "itemG1T5Updated"

  Scenario: Delete the created item
    Given Grupo1 is a user on todo.ly
    When he deletes the item that was last updated
    Then he should see the item as deleted "true"

    #el actor - pronombre en serenity he/she
