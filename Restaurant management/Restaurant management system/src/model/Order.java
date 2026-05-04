package model;

public class Order {

    private int orderid;
    private String ordername;
    private double price;

    // Constructor
    public Order(int orderid, String ordername, double price) {
        this.orderid = orderid;
        this.ordername = ordername;
        this.price = price;
    }

    public int getOrderid() {
        return orderid;
    }

    public void setOrderid(int orderid) {
        this.orderid = orderid;
    }

    public String getOrdername() {
        return ordername;
    }

    public void setOrdername(String ordername) {
        this.ordername = ordername;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Order [orderid=" + orderid + ", ordername=" + ordername + ", price=" + price + "]";
    }
}