Feature: Registrering med validering och tydliga felmeddelanden
  Som besökare vill jag kunna registrera en användare
  Så att jag får ett medlemsnummer när uppgifterna är korrekta
  Och tydliga felmeddelanden när något är fel (t.ex. efternamn, lösenord, villkor)


    Scenario Outline: Create complete registration
      Given I open registration page "file:///C:/Users/Lilia/Desktop/Mjukvarutestarutbildning/Testautomatisering%20och%20programmering/Register/Register.html" in "<Browser>"
      When I fill in the registration form with "<DateOfBirth>", "<FirstName>", "<LastName>", "<Email>", "<EmailConfirm>", "<Password>", "<ConfirmPassword>"

      And I submit the registration form
      Then I see the registration confirm message

      Examples:
        | Browser | DateOfBirth | FirstName | LastName  | Email                          | EmailConfirm                   | Password | ConfirmPassword |
        | Chrome  | 14/10/1990  | Lilian    | Hernandez | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | Hej123          |
        | firefox | 14/10/1990  | Lilian    | Hernandez | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | Hej123          |


  Scenario Outline: Create user and LastName missing
        Given I open registration page "file:///C:/Users/Lilia/Desktop/Mjukvarutestarutbildning/Testautomatisering%20och%20programmering/Register/Register.html" in "<Browser>"
        When I fill in the registration form with "<DateOfBirth>", "<FirstName>", "<LastName>", "<Email>", "<EmailConfirm>", "<Password>", "<ConfirmPassword>"
        And I submit the registration form
        Then I see fail message

        Examples:
          | Browser | DateOfBirth | FirstName | LastName | Email                          | EmailConfirm                   | Password | ConfirmPassword |
          | Chrome  | 14/10/1990  | Lilian    |          | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | Hej123          |
          | firefox | 14/10/1990  | Lilian    |          | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | Hej123          |


  Scenario Outline: Create user and password mismatch
    Given I open registration page "file:///C:/Users/Lilia/Desktop/Mjukvarutestarutbildning/Testautomatisering%20och%20programmering/Register/Register.html" in "<Browser>"
    When I fill in the registration form with "<DateOfBirth>", "<FirstName>", "<LastName>", "<Email>", "<EmailConfirm>", "<Password>", "<ConfirmPassword>"
    And I submit the registration form
    Then The passwords mismatch
    Examples:
      | Browser | DateOfBirth | FirstName | LastName  | Email                          | EmailConfirm                   | Password | ConfirmPassword |
      | Chrome  | 14/10/1990  | Lilian    | Hernandez | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | H#ej123         |
      | firefox | 14/10/1990  | Lilian    | Hernandez | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | HEJ123          |
      | Chrome  | 14/10/1990  | Lilian    | Hernandez | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | Heeej123        |
      | firefox | 14/10/1990  | Lilian    | Hernandez | lilian.hernandez90@outlook.com | lilian.hernandez90@outlook.com | Hej123   | hej123          |

  Scenario: Create user - Terms and conditions not accepted

    Given I open registration page "file:///C:/Users/Lilia/Desktop/Mjukvarutestarutbildning/Testautomatisering%20och%20programmering/Register/Register.html" in "Chrome"
    When I fill in the registration form with "14/10/1990", "Lilian", "Hernandez", "lilian.hernandez90@outlook.com", "lilian.hernandez90@outlook.com", "Hej123", "Hej123"
    And I complete all mandatory selections except terms and conditions
    Then I see terms and conditions error message

