package com.example.froye;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

/**
 * Improved CartActivity with confirmation dialogs
 * and better user experience
 */
public class CartActivity extends AppCompatActivity {

    private ImageView homeButton;
    private TextView orderTypeLabel, totalPrice, itemCountLabel;
    private LinearLayout orderItemsContainer;
    private Button cancelButton, orderButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        initializeViews();
        setupListeners();
        displayOrders();
    }

    private void initializeViews() {
        homeButton = findViewById(R.id.homeButton);
        orderTypeLabel = findViewById(R.id.orderTypeLabel);
        totalPrice = findViewById(R.id.totalPrice);
        orderItemsContainer = findViewById(R.id.orderItemsContainer);
        cancelButton = findViewById(R.id.cancelButton);
        orderButton = findViewById(R.id.orderButton);
    }

    private void setupListeners() {
        // Set order type
        orderTypeLabel.setText(MainActivity.orderType);

        // Home button
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Cancel button with confirmation
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!OrderManager.getInstance().hasOrders()) {
                    Toast.makeText(CartActivity.this, "Your cart is already empty", Toast.LENGTH_LONG).show();
                    return;
                }

                showCancelConfirmationDialog();
            }
        });

        // Order button with confirmation
        orderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!OrderManager.getInstance().hasOrders()) {
                    Toast.makeText(CartActivity.this, "Your cart is empty!", Toast.LENGTH_LONG).show();
                    return;
                }

                showOrderConfirmationDialog();
            }
        });
    }

    private void showCancelConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Cancel Order")
                .setMessage("Are you sure you want to cancel all items in your cart?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    OrderManager.getInstance().clearAllOrders();
                    Toast.makeText(CartActivity.this, "All orders cancelled", Toast.LENGTH_LONG).show();
                    finish();
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void showOrderConfirmationDialog() {
        String message = "Order Type: " + MainActivity.orderType + "\n\n" +
                "Total Items: " + OrderManager.getInstance().getTotalItemCount() + "\n" +
                "Total Price: ₱" + OrderManager.getInstance().getTotalPrice() + "\n\n" +
                "Confirm your order?";

        new AlertDialog.Builder(this)
                .setTitle("Confirm Order")
                .setMessage(message)
                .setPositiveButton("Confirm", (dialog, which) -> {
                    processOrder();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void processOrder() {
        String orderSummary = "ORDER CONFIRMED!\n\n" +
                MainActivity.orderType + "\n\n" +
                OrderManager.getInstance().getOrderSummary();

        Toast.makeText(this, orderSummary, Toast.LENGTH_LONG).show();

        // Clear orders after confirming
        OrderManager.getInstance().clearAllOrders();

        // Go back to main activity
        finish();
    }

    private void displayOrders() {
        orderItemsContainer.removeAllViews();

        List<OrderManager.OrderItem> orders = OrderManager.getInstance().getAllOrders();

        if (orders.isEmpty()) {
            displayEmptyCart();
            return;
        }

        // Display each order item
        for (OrderManager.OrderItem item : orders) {
            addOrderItemView(item);
        }

        // Update total price
        int total = OrderManager.getInstance().getTotalPrice();
        totalPrice.setText("₱" + total);
    }

    private void displayEmptyCart() {
        TextView emptyText = new TextView(this);
        emptyText.setText("Your cart is empty\n\nAdd items from the menu to get started!");
        emptyText.setTextSize(16);
        emptyText.setTextColor(0xFF999999);
        emptyText.setPadding(0, 40, 0, 40);
        emptyText.setGravity(android.view.Gravity.CENTER);
        orderItemsContainer.addView(emptyText);

        totalPrice.setText("₱0");
    }

    private void addOrderItemView(OrderManager.OrderItem item) {
        LinearLayout orderRow = new LinearLayout(this);
        orderRow.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        orderRow.setOrientation(LinearLayout.HORIZONTAL);
        orderRow.setPadding(0, 12, 0, 12);

        // Item name
        TextView itemName = new TextView(this);
        itemName.setText(item.name);
        itemName.setTextSize(16);
        itemName.setTextColor(0xFF000000);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                2.0f
        );
        itemName.setLayoutParams(nameParams);

        // Quantity
        TextView quantity = new TextView(this);
        quantity.setText(String.valueOf(item.quantity));
        quantity.setTextSize(16);
        quantity.setTextColor(0xFF000000);
        quantity.setGravity(android.view.Gravity.CENTER);
        LinearLayout.LayoutParams qtyParams = new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1.0f
        );
        quantity.setLayoutParams(qtyParams);

        // Price
        TextView price = new TextView(this);
        price.setText("₱" + (item.price * item.quantity));
        price.setTextSize(16);
        price.setTextColor(0xFF000000);
        price.setGravity(android.view.Gravity.END);
        LinearLayout.LayoutParams priceParams = new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1.0f
        );
        price.setLayoutParams(priceParams);

        orderRow.addView(itemName);
        orderRow.addView(quantity);
        orderRow.addView(price);

        orderItemsContainer.addView(orderRow);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh orders when returning to this activity
        displayOrders();
        orderTypeLabel.setText(MainActivity.orderType);
    }
}