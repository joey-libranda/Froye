package com.example.froye;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView logoutButton;
    private RadioGroup orderTypeGroup;
    private RadioButton rbDineIn, rbTakeOut;
    private TextView menuText;
    private ImageView appetizerButton, chickenWingsButton, dessertButton;
    private Button cancelButton, basketButton;

    public static String orderType = "DINE-IN";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        logoutButton = findViewById(R.id.logoutButton);
        orderTypeGroup = findViewById(R.id.orderTypeGroup);
        rbDineIn = findViewById(R.id.rbDineIn);
        rbTakeOut = findViewById(R.id.rbTakeOut);
        menuText = findViewById(R.id.menuText);
        appetizerButton = findViewById(R.id.appetizerButton);
        chickenWingsButton = findViewById(R.id.chickenWingsButton);
        dessertButton = findViewById(R.id.dessertButton);
        cancelButton = findViewById(R.id.cancelButton);
        basketButton = findViewById(R.id.basketButton);

        // Set initial radio button style
        updateRadioButtonStyle();

        // Radio button selection listener
        orderTypeGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbDineIn) {
                    orderType = "DINE-IN";
                } else if (checkedId == R.id.rbTakeOut) {
                    orderType = "TAKE-OUT";
                }
                updateRadioButtonStyle();
            }
        });

        // Logout button - goes back to Welcome page
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Clear all orders
                OrderManager.getInstance().clearAllOrders();

                Intent intent = new Intent(MainActivity.this, WelcomeFroye.class);
                startActivity(intent);
                finish();
            }
        });

        // Menu text click (optional - can show message or do nothing)
        menuText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Browse our menu categories below", Toast.LENGTH_LONG).show();
            }
        });

        // Appetizer button
        appetizerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AppetizerActivity.class);
                startActivity(intent);
            }
        });

        // Chicken Wings button
        chickenWingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ChickenWingsActivity.class);
                startActivity(intent);
            }
        });

        // Dessert button
        dessertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DessertActivity.class);
                startActivity(intent);
            }
        });

        // Cancel button - clears all orders
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!OrderManager.getInstance().hasOrders()) {
                    Toast.makeText(MainActivity.this, "No orders to cancel", Toast.LENGTH_LONG).show();
                    return;
                }
                OrderManager.getInstance().clearAllOrders();
                Toast.makeText(MainActivity.this, "All orders cancelled", Toast.LENGTH_LONG).show();
            }
        });

        // Basket button - goes to cart
        basketButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CartActivity.class);
                startActivity(intent);
            }
        });
    }

    private void updateRadioButtonStyle() {
        // Reset both radio buttons to default state
        rbDineIn.setAlpha(0.3f);
        rbDineIn.setScaleX(1.0f);
        rbDineIn.setScaleY(1.0f);

        rbTakeOut.setAlpha(0.3f);
        rbTakeOut.setScaleX(1.0f);
        rbTakeOut.setScaleY(1.0f);

        // Highlight the selected radio button
        if (rbDineIn.isChecked()) {
            rbDineIn.setAlpha(1.0f);
            rbDineIn.setScaleX(1.05f);
            rbDineIn.setScaleY(1.05f);
        } else if (rbTakeOut.isChecked()) {
            rbTakeOut.setAlpha(1.0f);
            rbTakeOut.setScaleX(1.05f);
            rbTakeOut.setScaleY(1.05f);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh radio button style when returning to this activity
        updateRadioButtonStyle();
    }
}