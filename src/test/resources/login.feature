Feature: GitHub Login Testing

  Scenario: Username and password too short
    Given user enters username "abc" and password "123"
    When login is attempted
    Then system should return "username & password length must be > 4"

  Scenario: Invalid login
    Given user enters username "klu2300032431" and password "wrongPass123"
    When login is attempted
    Then system should return "❌ Invalid login"

  Scenario: Valid login
    Given user enters username "avramkumar" and password "Klu@02322500"
    When login is attempted
    Then system should return "✅ Logged in successfully"
