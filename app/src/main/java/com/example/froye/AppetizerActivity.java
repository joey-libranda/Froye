package com.example.froye;

/**
 * Improved AppetizerActivity using BaseMenuActivity
 * to reduce code duplication and improve maintainability
 */
public class AppetizerActivity extends com.example.froye.BaseMenuActivity {

    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_appetizer;
    }

    @Override
    protected String getCategoryName() {
        return "Appetizers";
    }

    @Override
    protected void initializeMenuItems() {
        addMenuItem("Onion Rings", 65, R.id.checkOnionRings);
        addMenuItem("Mojos", 55, R.id.checkMojos);
        addMenuItem("Fries", 70, R.id.checkFries);
        addMenuItem("Mozzarella Sticks", 85, R.id.checkMozzarella);
        addMenuItem("Coleslaw", 75, R.id.checkColeslaw);
    }
}