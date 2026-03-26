package com.Restaurant;
import java.util.Scanner;
public class RestaurantBilling {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] items = new String[50];
        int[] qty = new int[50];
        double[] price = new double[50];

        int count = 0;
        double total = 0;

        while (true) {
            System.out.print("Enter item name: ");
            items[count] = sc.nextLine();

            System.out.print("Enter quantity: ");
            qty[count] = sc.nextInt();

            System.out.print("Enter price: ");
            price[count] = sc.nextDouble();

            total += qty[count] * price[count];
            count++;

            sc.nextLine(); 

            System.out.print("Add more items? (yes/no): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }
        }
        System.out.println("\n===== BILL =====");
        for (int i = 0; i < count; i++) {
            System.out.println(items[i] + " x " + qty[i] + " = " + (qty[i] * price[i]));
        }

        double gst = total * 0.05; // 5% GST
        double finalAmount = total + gst;

        System.out.println("---------------------");
        System.out.println("Total: " + total);
        System.out.println("GST (5%): " + gst);
        System.out.println("Final Amount: " + finalAmount);
    }
}
