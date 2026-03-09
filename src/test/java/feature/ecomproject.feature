Feature:Launch Webpage Feature

Background:Displays background text
    Given Background display

    @Smoke @Regression
Scenario:  successful Page launch 
    Given User launches the Browser
    When User navigate to the page
    
       @Smoke @Regression
 Scenario:Successful selection of first item
    Given  User selects Boys Clothing
    When  Selection of T-shirts
    Then selection of an Item
    
    @Smoke @Regression
 Scenario:Selction of Size and Quantity
    Given  User selects the Size 
    Then User selects the Quantity
    
    @Smoke @Regression
Scenario:Products added to cart
    Given User adds the product to cart
    
    @Smoke @Regression
Scenario:Selection of Home Furnishing
   Given user hovers HomeFurnishing Menu
   Then User selects towels
   Then User selects an item   
    
   @Smoke @Regression
Scenario:Adding Towel to Cart
    Given User adds towel to cart
   
   @Smoke @Regression 
Scenario:View Cart and Checkout
     Given User views the product in cart
     Then User checkout the product
     
      @Smoke @Regression
Scenario:Login to Checkout
     Given User clicks Login Button
     When fills the form 
          |Email|Password|
          |writetoramyasenthil@gmail.com|password123|
    
      @Smoke @Regression
Scenario:closes the Website
      Given User closes the Webpage
      


 





   