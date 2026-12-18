Feature: Combined Mobile (Appium) and REST API Automation Suite

  @mobile @android
  Scenario: Launch Android Settings app and verify home screen title
    Given the user launches the mobile application
    Then the mobile home screen header should be visible

  @api
  Scenario: Verify GET endpoint returns expected resource
    When the client sends a GET request to "/todos/1"
    Then the response status code should be 200
    And the response JSON field "id" should equal 1
    And the response JSON boolean field "completed" should be false

  @api
  Scenario: Verify POST endpoint creates a new resource
    When the client sends a POST request to "/posts" with title "Appium SDET Portfolio" and body "Automated API validation" for userId 1
    Then the response status code should be 201
    And the response JSON string field "title" should equal "Appium SDET Portfolio"
