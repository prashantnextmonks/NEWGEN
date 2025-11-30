@NewGenLoginPageValidation
  Feature: NewGen Login Page Validation

    @LoginPageValidation
    Scenario Outline: TC01: Validate Login Page of the user into Newgen Application
      Given User goes to <NewGen_url>
      When User waits for NewGen page to load
      And User enter <UserName> on LoginPage
      And User enter <Password> on login page
      Then User sucessfully enter the NewGen Application
      Examples:
        | NewGen_url            | UserName           | Password |
        |https://www.google.com | shammi.pr@gmail.com| Abc      |


