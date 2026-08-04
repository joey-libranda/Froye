package com.example.froye;

/**
 * DessertActivity using BaseMenuActivity
 */
public class DessertActivity extends com.example.froye.BaseMenuActivity {

    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_dessert;
    }

    @Override
    protected String getCategoryName() {
        return "Desserts";
    }

    @Override
    protected void initializeMenuItems() {
        addMenuItem("Brownies", 45, R.id.checkBrownies);
        addMenuItem("Apple Pie", 65, R.id.checkApplePie);
        addMenuItem("Mini Doughnuts", 70, R.id.checkMiniDoughnuts);
        addMenuItem("Strawberry Cheesecake", 85, R.id.checkCheesecake);
        addMenuItem("Chocolate Ice Cream", 75, R.id.checkChocolateIceCream);
    }
}