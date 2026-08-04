package com.example.froye;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Improved OrderManager with additional helper methods
 * and thread-safe operations
 */
public class OrderManager {
    private static OrderManager instance;
    private Map<String, OrderItem> orders;

    private OrderManager() {
        orders = new HashMap<>();
    }

    public static synchronized OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    /**
     * Add an order or increment quantity if it already exists
     */
    public synchronized void addOrder(String itemName, int price) {
        if (orders.containsKey(itemName)) {
            OrderItem item = orders.get(itemName);
            item.quantity++;
        } else {
            orders.put(itemName, new OrderItem(itemName, price, 1));
        }
    }

    /**
     * Remove an order or decrement quantity
     */
    public synchronized void removeOrder(String itemName) {
        if (orders.containsKey(itemName)) {
            OrderItem item = orders.get(itemName);
            item.quantity--;
            if (item.quantity <= 0) {
                orders.remove(itemName);
            }
        }
    }

    /**
     * Remove all instances of an item
     */
    public synchronized void removeAllOfItem(String itemName) {
        orders.remove(itemName);
    }

    /**
     * Check if a specific item exists in the order
     */
    public synchronized boolean hasItem(String itemName) {
        return orders.containsKey(itemName);
    }

    /**
     * Get quantity of a specific item
     */
    public synchronized int getItemQuantity(String itemName) {
        if (orders.containsKey(itemName)) {
            return orders.get(itemName).quantity;
        }
        return 0;
    }

    /**
     * Get all orders as a list
     */
    public synchronized List<OrderItem> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    /**
     * Calculate total price of all orders
     */
    public synchronized int getTotalPrice() {
        int total = 0;
        for (OrderItem item : orders.values()) {
            total += item.price * item.quantity;
        }
        return total;
    }

    /**
     * Clear all orders
     */
    public synchronized void clearAllOrders() {
        orders.clear();
    }

    /**
     * Check if there are any orders
     */
    public synchronized boolean hasOrders() {
        return !orders.isEmpty();
    }

    /**
     * Get total number of items (sum of all quantities)
     */
    public synchronized int getTotalItemCount() {
        int count = 0;
        for (OrderItem item : orders.values()) {
            count += item.quantity;
        }
        return count;
    }

    /**
     * Get formatted order summary
     */
    public synchronized String getOrderSummary() {
        if (orders.isEmpty()) {
            return "No items ordered";
        }

        StringBuilder summary = new StringBuilder();
        for (OrderItem item : orders.values()) {
            summary.append(item.quantity).append("x ").append(item.name);
            summary.append(" (₱").append(item.price * item.quantity).append(")");
            summary.append("\n");
        }
        summary.append("\nTotal: ₱").append(getTotalPrice());
        return summary.toString();
    }

    /**
     * Inner class representing an order item
     */
    public static class OrderItem {
        public String name;
        public int price;
        public int quantity;

        public OrderItem(String name, int price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        @Override
        public String toString() {
            return quantity + "x " + name + " (₱" + (price * quantity) + ")";
        }
    }
}