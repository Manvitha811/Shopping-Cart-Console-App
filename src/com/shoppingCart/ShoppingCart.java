package com.shoppingCart;

import java.util.LinkedList;
import java.util.Scanner;
class Item{
    String name;
    int quantity;
    double price;
    public Item(String name,int quantity,double price){
        this.name=name;
        this.quantity=quantity;
        this.price=price;
    }
    public double getTotal(){
        return quantity*price;
    }
    @Override
    public String toString(){
        return name +"[ Quantity : " +quantity + ",Pirce :" +price + "total:" + getTotal()+ "]";
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        LinkedList<Item> cart = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println(" 1.Add Item");
            System.out.println(" 2.Remove Item");
            System.out.println("3.update Quantity and Price");
            System.out.println(" 4.View First Added Item");
            System.out.println(" 5.View Last Added Item");
            System.out.println(" 6.View All Items &Total Bills");
            System.out.println("7.clear the cart");
            System.out.println(" 8.Exit");
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter item name: ");
                    String itemName = scanner.nextLine();
                    System.out.println("Enter item quantity: ");
                    int itemQuantity = scanner.nextInt();
                    System.out.println("Enter item price: ");
                    double itemPrice = scanner.nextDouble();
                    scanner.nextLine(); // Consume the newline character
                    Item item = new Item(itemName, itemQuantity, itemPrice);
                    cart.add(item);
                    System.out.println(itemName + " added to cart.");
                    break;
                case 2:
                    if(!cart.isEmpty()) {
                        System.out.println("Enter item name to remove: ");
                        String itemToRemove = scanner.nextLine();
                        boolean isremoved = cart.removeIf(i -> i.name.equalsIgnoreCase(itemToRemove));

                        if (isremoved) {
                            System.out.println(itemToRemove + " removed from cart.");
                        } else {
                            System.out.println(itemToRemove + " not found in cart.");
                        }
                    } else {
                        System.out.println("Cart is empty.");
                    }
                    break;

                case 3:
                    System.out.println("Enter item name to update: ");
                    String itemToUpdate = scanner.nextLine();
                    boolean updated = false;
                    for (Item i : cart) {
                        if (i.name.equalsIgnoreCase(itemToUpdate)) {
                            System.out.println("Enter new quantity: ");
                            int newQuantity = scanner.nextInt();
                            System.out.println("Enter new price: ");
                            double newPrice = scanner.nextDouble();
                            scanner.nextLine(); // Consume the newline character
                            i.quantity = newQuantity;
                            i.price = newPrice;
                            System.out.println(itemToUpdate + " updated in cart.");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println(itemToUpdate + " not found in cart.");
                    }
                    break;
                case 4:
                    if (!cart.isEmpty()) {
                        System.out.println("First added item: " + cart.getFirst());
                    } else {
                        System.out.println("Cart is empty.");
                    }
                    break;

                case 5:
                    if (!cart.isEmpty()) {
                        System.out.println("Last added item: " + cart.getLast());
                    } else {
                        System.out.println("Cart is empty.");
                    }
                    break;

                case 6:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                    } else {
                        double total=0;
                        System.out.println("Items in the cart");
                        for(Item i:cart){
                            System.out.println(i);
                            total += i.getTotal();
                        }
                        System.out.println("Total Bill :"+total);
                    }
                    break;

                case 7:
                    cart.clear();
                    System.out.println("Cart cleared.");
                    break;
                case 8:
                    System.out.println("Thank you for shopping");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}
