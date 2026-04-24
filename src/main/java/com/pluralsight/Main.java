package com.pluralsight;
import com.pluralsight.model.Product;

import java.util.ArrayList;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Product>productList = new ArrayList<>();

        Product p1 = new Product("Katjes Gummies", 8.99);
        Product p2 = new Product("Iphone Case", 15.99);
        Product p3 = new Product("Pink Keyboard",49.99);
        Product p4 = new Product("Mnemosyne Notebook", 15.99);



        productList.add(p1);
        productList.add(p2);
        productList.add(p3);
        productList.add(p4);

        for (Product product : productList) {
            System.out.println(product.getName() + " " + product.getPrice());
        }
  //
        }

}