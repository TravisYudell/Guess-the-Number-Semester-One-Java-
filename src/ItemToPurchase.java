// Lexine Appiah
// 11/25/2024
// CSC111
// Problem Set #6

// This program is building an Online Shopping Cart. The program is storing the internal data and behaviors of this
// object. This is the blueprint of an OnLine Shopping Cart.

public class ItemToPurchase {

    //Entering the fields and specifying them to be private
    private String itemName;
    private double itemPrice;
    private int itemQuantity;

    //Creating a constructor for the Item object for the given item, and to initialize itemPrice to 0.0
//and itemQuantity to 0
    public ItemToPurchase() {
        itemName = "none";
        itemPrice = 0.0;
        itemQuantity = 0;
    }

    //Building second constructor to assign item name, price, and quantity
    public ItemToPurchase(String Name, double Price, int Quantity) {
        itemName = Name;
        itemPrice = Price;
        itemQuantity = Quantity;
    }

    //Creating an accessor method to access the name of the item
    public String getName() {
        String name1 = itemName;
        return name1;
    }

    //Creating a mutator method to modify the name of the item
//Passing in String itemName into the setName method as a parameter
    public void setName(String newName) {
        itemName = newName;
    }

    //Creating an accessor method to access the price of the item
    public double getPrice() {
        double price1 = itemPrice;
        return price1;
    }

    //Creating a mutator method to modify the price of the item
//Passing in double itemPrice into the setPrice method as a parameter
    public void setPrice(double newPrice) {
        itemPrice = newPrice;
    }

    //Creating an accessor method to access the quantity of the item
    public int getQuantity() {
        int quantity1 = itemQuantity;
        return quantity1;
    }

    //Creating a mutator method to modify the quality of the item
//Passing in int itemQuantity into the setQuantity method as a parameter
    public void setQuantity(int newQuantity) {
        itemQuantity = newQuantity;
    }

    //Creating an accessor method to calculate the subtotal
    public double calcSubtotal() {
        double subtotal = itemPrice * itemQuantity;
        return subtotal;
    }

    //Creating a toString method to convert the item name, quantity, price, and subtotal
//into a String
    public String printItemCost() {
        return itemName + " " + itemQuantity + " @ $" + itemPrice + " = $";
    }

//Finished Class File
}
