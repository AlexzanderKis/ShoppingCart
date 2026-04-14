package org.ShoppingCart;

import java.util.*;
//    HashMap<String, Integer> mart = new HashMap<>();
//    mart.put("Хлеб", 100);
//    mart.put("Яблоки", 200);
//    mart.put("Молоко", 300);
public class Calculations {
    public static void userStuff(int[] price, String[] products, int[] quantitiesOfProd) {
        while (true) {
            Scanner sc = new Scanner(System.in);
            String userInput = sc.nextLine();

            if (userInput.equalsIgnoreCase("q")) {
                break;
            }

            // массив, где в каждой ячейке будет храниться выбранное пользователем количество того товара,
            // чей номер совпадает с номером ячейки.
            String[] parts = userInput.split("\\s+"); // [productNumber, productQuantity]

            if (parts.length != 2) {
                System.out.println("need 2 nums");
                continue;
            }
            int productNumber = Integer.parseInt(parts[0]) - 1; // переход к индексу массива
            int productQuantity = Integer.parseInt(parts[1]);

            int totalSumPerProduct = price[productNumber] * productQuantity; // Total price per qnt of 1 product
            quantitiesOfProd[productNumber] += productQuantity; // считает количество одного выбранного продукта

            System.out.printf("""
                    Added product %s in quantity of %d
                    """, products[productNumber], productQuantity);

            System.out.printf("""
                    Total price per product %d
                    """, totalSumPerProduct);
//            System.out.println("parts[] -> " + Arrays.toString(parts));
//            System.out.println("quantitiesOfProd[] -> " + Arrays.toString(quantitiesOfProd));
        }
    }

    public static void allCalc(int[] qnt, int[] price, String[] products) {
        int total = 0;
        for (int i = 0; i < products.length; i++) {
            if (qnt[i] > 0) {
                int currentPrice = price[i] * qnt[i];
                total += currentPrice;
                System.out.printf("""
                        %s for %d rub/qnt in quantity of %d is %d rub in total
                        """, products[i], price[i], qnt[i], currentPrice);
            }
        }
        System.out.printf("""
                Total cart: %d
                """, total);
        System.out.println("bye");
    }
}