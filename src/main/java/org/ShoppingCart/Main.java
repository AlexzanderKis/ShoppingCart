package org.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        String[] products = {"Хлеб", "Яблоки", "Молоко"};
        int[] price = {100, 200, 300};
        int[] quantitiesOfProd = new int[products.length]; // [productQuantity_1, productQuantity_2, producQuantity_3]

        ViewMenu.showMenu(price, products);
        Calculations.userStuff(price, products, quantitiesOfProd);
        Calculations.allCalc(quantitiesOfProd, price, products);
    }
}