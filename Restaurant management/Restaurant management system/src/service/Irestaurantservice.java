package service;

import java.util.ArrayList;
import model.Order;

public interface IrestaurantService {

    String addOrder(Order ord);

    Order getOrderById(int orderId);

    ArrayList<Order> getAllOrderList();

    String deleteOrder(int id);

    String updateOrder(int id, String newName);
}