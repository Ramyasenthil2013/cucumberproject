Feature:Launch Webpage Feature
Scenario:  successful Page launch 
    Given User launches the Browser
    When User navigate to the page
       
 Scenario:Successful selection of first item
    Given  User selects Boys Clothing
    When  Selection of T-shirts
    Then selection of an Item
    
 Scenario:Selction of Size and Quantity
    Given  User selects the Size 
    Then User selects the Quantity
    
Scenario:Products added to cart
    Given User adds the product to cart
    
Scenario:Selection of Home Furnishing
   Given user hovers HomeFurnishing Menu
   Then User selects towels
   Then User selects an item   
    

Scenario:Adding Towel to Cart
    Given User adds towel to cart
    
Scenario:View Cart and Checkout
     Given User views the product in cart
     Then User checkout the product



   