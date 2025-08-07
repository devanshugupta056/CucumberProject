Feature: Amazon Document

Scenario: Userid Testing
  Given i open "chrome" with url "https://www.amazon.in" i intialize report "amazonlogin" for test "test21"
  When i click signin
  And enter valid userid "paragguide@yahoo.co.in"
  And click continue button
  Then validate userid and password should be displayed
  And one way line railway "hii" so go there "bye"
  
Scenario: Password testing
  When i enter password "RMinfotech12#&&"  
  Then validate password