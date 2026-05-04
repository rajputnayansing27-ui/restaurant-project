package controller;

import java.util.List;
import java.util.Scanner;

import model.Order;
import service.ServiceOrderImpl;

public class RestaurantController {

    public static void main(String[] args) {

        ServiceOrderImpl ordimpl = new ServiceOrderImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. ADD ORDER");
            System.out.println("2. VIEW ORDER");
            System.out.println("3. UPDATE ORDER");
            System.out.println("4. VIEW ALL ORDER");
            System.out.println("5. DELETE ORDER");
            System.out.println("6. EXIT");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("---- ADD ORDER ----");

                    System.out.print("Enter order id: ");
                    int ordid = sc.nextInt();

                    System.out.print("Enter dish name: ");
                    String ordname = sc.next();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    Order od = new Order(ordid, ordname, price);
                    System.out.println(ordimpl.addOrder(od));
                    break;

                case 2:
                    System.out.println("---- VIEW ORDER ----");

                    System.out.print("Enter order id: ");
                    int orderid = sc.nextInt();

                    Order result2 = ordimpl.getOrderById(orderid);

                    if (result2 != null) {
                        System.out.println(result2);
                    } else {
                        System.out.println("Order not found");
                    }
                    break;

                case 3:
                    System.out.println("---- UPDATE ORDER ----");

                    System.out.print("Enter order id: ");
                    int id = sc.nextInt();

                    System.out.print("Enter new name: ");
                    String name = sc.next();

                    System.out.println(ordimpl.updateOrder(id, name));
                    break;

                case 4:
                    System.out.println("---- VIEW ALL ORDERS ----");

                    List<Order> allorderList = ordimpl.getAllOrderList();

                    if (allorderList.isEmpty()) {
                        System.out.println("No orders available");
                    } else {
                        for (Order p1 : allorderList) {
                            System.out.println(p1);
                        }
                    }
                    break;

                case 5:
                    System.out.println("---- DELETE ORDER ----");

                    System.out.print("Enter order id: ");
                    int delId = sc.nextInt();

                    System.out.println(ordimpl.deleteOrder(delId));
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}