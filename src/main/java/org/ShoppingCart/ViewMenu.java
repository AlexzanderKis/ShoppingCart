package org.ShoppingCart;

public class ViewMenu {

    public static void showMenu(int[] price, String[] products) {
        System.out.println("""                
                ?showMenu?""");
        System.out.println("""
                Список возможных товаров для покупки:""");
        for (int i = 0; i < products.length; i++) {
            System.out.printf("""
                    %d -> %s - %d руб/шт
                    """, i + 1, products[i], price[i]);
        }
    }
}
