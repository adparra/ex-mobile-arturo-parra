# language: en
# File: src/test/resources/features/login.feature

@mobile @regression
Feature: Login in SwagLabs Mobile App
  As a SwagLabs user
  I want to be able to log in to the mobile application
  So that I can access the product catalog

  Background:
    Given the user is on the SwagLabs login screen

  @smoke @successful_login
  Scenario: Successful login with standard user
    When the user enters credentials for user type "standard"
    And the user taps the login button
    Then the user should see the products screen
    And the screen title should be "PRODUCTS"
    And there should be at least 1 product in the list

  @successful_login @full_validation
  Scenario Outline: Successful login with different valid users
    When the user enters username "<username>" and password "<password>"
    And the user taps the login button
    Then the user should see the products screen
    And the screen title should be "PRODUCTS"
    And there should be at least <minimum_quantity> products in the list

    Examples:
      | username      | password     | minimum_quantity |
      | standard_user | secret_sauce | 1                |
      | problem_user  | secret_sauce | 1                |

  @negative @failed_login
  Scenario Outline: Failed login with invalid credentials
    When the user enters username "<username>" and password "<password>"
    And the user taps the login button
    Then the user should see an error message
    And the message should contain "<expected_message>"

    Examples:
      | username        | password        | expected_message                                        |
      | invalid_user    | secret_sauce    | Username and password do not match any user in this service |
      | standard_user   | wrong_password  | Username and password do not match any user in this service |
      | locked_out_user | secret_sauce    | Sorry, this user has been locked out                    |