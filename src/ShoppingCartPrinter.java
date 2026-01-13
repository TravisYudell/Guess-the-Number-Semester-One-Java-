// Lexine Appiah
// 11/25/2024
// CSC111
// Problem Set #6

// This program will prompt the user to input two grocery items of their choosing, and will prompt the user to enter the
// quantity and price of each item. Next, the program will calculate the total cost for each item. Finally, the program
// will add the total costs of each item together in order to output the subtotal of the user's shopping cart.

import java.util.Scanner;

public class ShoppingCartPrinter {
    public static void main(String[] args) {
        //Adding the Scanner package for user input
        Scanner console = new Scanner(System.in);

        //Building constructors for the items
        ItemToPurchase item1 = new ItemToPurchase();
        ItemToPurchase item2 = new ItemToPurchase();

        //Adding a header for Item 1
        System.out.println("Item 1");
        System.out.println("<><><><><><><><><><><><><><><>");

        //Prompting the user to enter the name of item 1
        System.out.println("Enter the item name:");
        String Name = console.nextLine();
        //Calling the setName method
        item1.setName(Name);

        //Prompting the user to enter the price of item 1
        System.out.println("Enter the item price:");
        double Price = console.nextDouble();
        //Calling the setPrice method
        item1.setPrice(Price);

        //Prompting the user to enter the quantity of item 1
        System.out.println("Enter the item quantity:");
        int Quantity = console.nextInt();
        //Calling the setQuantity method
        item1.setQuantity(Quantity);

        System.out.println("------------------------------");

        //Calling the nextLine() method to reset the previous input from item 1
        String reset = console.nextLine();

        //Adding a header for Item 2
        System.out.println("Item 2");
        System.out.println("<><><><><><><><><><><><><><><>");

        //Prompting the user to enter the name of item 2
        System.out.println("Enter the item name:");
        String Name2 = console.nextLine();
        //Calling the setName method
        item2.setName(Name2);

        //Prompting the user to enter the price of item 2
        System.out.println("Enter the item price:");
        double Price2 = console.nextDouble();
        //Calling the setPrice method
        item2.setPrice(Price2);

        //Prompting the user to enter the quantity of item 2
        System.out.println("Enter the item quantity:");
        int Quantity2 = console.nextInt();
        //Calling the setQuantity method
        item2.setQuantity(Quantity2);

        System.out.println("------------------------------");

        //Printing the total cost for item 1
        System.out.println("TOTAL COST");
        String output1 = item1.printItemCost();
        //Calling the calcSubtotal method
        double newSub1 = item1.calcSubtotal();
        System.out.printf(output1 + "%.2f%n", newSub1);

        //Printing the total cost of item 2
        String output2 = item2.printItemCost();
        //Calling the calcSubtotal method
        double newSub2 = item2.calcSubtotal();
        System.out.printf(output2 + "%.2f%n", newSub2);

        //Computing the total cost of the shopping cart
        System.out.println("<><><><><><><><><><><><><><><>");
        System.out.printf("$" + "%.2f%n", (newSub1 + newSub2));
    }
}
//Finished Client File
