package service;

import java.util.ArrayList;
import model.Order;

public class ServiceOrderImpl implements IrestaurantService {

    ArrayList<Order> al = new ArrayList<>();

    @Override
    public String addOrder(Order ord) {
        al.add(ord);
        return "Order added successfully";
    }

    @Override
    public Order getOrderById(int orderId) {
        for (Order p : al) {
            if (p.getOrderid() == orderId) {
                return p;
            }
        }
        return null;
    }

    @Override
    public ArrayList<Order> getAllOrderList() {
        return al;
    }

    @Override
    public String deleteOrder(int id) {
        for (Order p : al) {
            if (p.getOrderid() == id) {
                al.remove(p);
                return "Order deleted successfully";
            }
        }
        return "Order not found";
    }

    @Override
    public String updateOrder(int id, String newName) {
        for (Order r : al) {
            if (r.getOrderid() == id) {
                r.setOrdername(newName);
                return "Order updated successfully";
            }
        }
        return "Order not found";
    }

    @Override
    public String toString() {
        return "ServiceOrderImpl [al=" + al + "]";
    }
}