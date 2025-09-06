Feature: End-to-End Purchase Flow

  Scenario: User registers, logs in, adds a product to the cart, and completes purchase
    Given the user is on Demoblaze home page
    When the user signs up with a new username and password
    And the user logs in with the same credentials
    And the user clicks on "Laptops" category
    And the user adds the first product to the cart
    And the user goes to the cart page
    And the user places an order with name "Sindhu" and country "India" and city "Hyderabad"
    Then the order should be placed successfully
