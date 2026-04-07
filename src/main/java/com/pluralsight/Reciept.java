package com.pluralsight;

public interface Reciept {
    public static void main(String[] args) {

        // 1. Item name and price
        String itemName = "apples";
        double itemPrice = 7.10;

        // 2. Quantity
        int quantity = 3;

        // Calculate total cost
        double total = itemPrice * quantity;

        // 3. Print the sentence
        System.out.println("You bought " + quantity + " " + itemName + " for $" + total);

    }
}
