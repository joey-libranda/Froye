package com.example.froye;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Base class for menu activities to reduce code duplication
 * and provide common functionality
 */
public abstract class BaseMenuActivity extends AppCompatActivity {

    private ImageView homeButton;
    private Button doneButton;
    private List<String> currentPageOrders;
    private Map<String, MenuItem> menuItems;

    protected static class MenuItem {
        String name;
        int price;
        int checkBoxId;

        MenuItem(String name, int price, int checkBoxId) {
            this.name = name;
            this.price = price;
            this.checkBoxId = checkBoxId;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());

        currentPageOrders = new ArrayList<>();
        menuItems = new HashMap<>();

        initializeMenuItems();
        initializeViews();
        setupListeners();
    }

    /**
     * Override this to return the layout resource ID
     */
    protected abstract int getLayoutResourceId();

    /**
     * Override this to return the category name (e.g., "Appetizers")
     */
    protected abstract String getCategoryName();

    /**
     * Override this to initialize menu items specific to each category
     */
    protected abstract void initializeMenuItems();

    /**
     * Add a menu item to the activity
     */
    protected void addMenuItem(String name, int price, int checkBoxId) {
        menuItems.put(name, new MenuItem(name, price, checkBoxId));
    }

    private void initializeViews() {
        homeButton = findViewById(R.id.homeButton);
        doneButton = findViewById(R.id.doneButton);
    }

    private void setupListeners() {
        // Home button
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Setup checkbox listeners
        for (final Map.Entry<String, MenuItem> entry : menuItems.entrySet()) {
            CheckBox checkBox = findViewById(entry.getValue().checkBoxId);
            if (checkBox != null) {
                // Restore checkbox state if item exists in OrderManager
                checkBox.setChecked(OrderManager.getInstance().hasItem(entry.getKey()));

                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        handleCheckboxChange(entry.getKey(), entry.getValue().price, isChecked);
                    }
                });
            }
        }

        // Done button
        doneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleDoneButton();
            }
        });
    }

    private void handleCheckboxChange(String itemName, int price, boolean isChecked) {
        if (isChecked) {
            OrderManager.getInstance().addOrder(itemName, price);
            currentPageOrders.add(itemName);
        } else {
            OrderManager.getInstance().removeOrder(itemName);
            currentPageOrders.remove(itemName);
        }
    }

    private void handleDoneButton() {
        if (currentPageOrders.isEmpty()) {
            Toast.makeText(this, "No items selected from " + getCategoryName(), Toast.LENGTH_LONG).show();
        } else {
            StringBuilder message = new StringBuilder(getCategoryName() + " added:\n");
            for (String item : currentPageOrders) {
                message.append("• ").append(item).append("\n");
            }
            Toast.makeText(this, message.toString(), Toast.LENGTH_LONG).show();
        }
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Update checkbox states when returning to this activity
        for (Map.Entry<String, MenuItem> entry : menuItems.entrySet()) {
            CheckBox checkBox = findViewById(entry.getValue().checkBoxId);
            if (checkBox != null) {
                boolean isChecked = OrderManager.getInstance().hasItem(entry.getKey());
                checkBox.setChecked(isChecked);
                if (isChecked && !currentPageOrders.contains(entry.getKey())) {
                    currentPageOrders.add(entry.getKey());
                }
            }
        }
    }
}
