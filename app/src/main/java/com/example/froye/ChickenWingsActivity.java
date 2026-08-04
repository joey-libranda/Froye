package com.example.froye;

/**
 * ChickenWingsActivity using BaseMenuActivity
 */
public class ChickenWingsActivity extends com.example.froye.BaseMenuActivity {

    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_chicken_wings;
    }

    @Override
    protected String getCategoryName() {
        return "Chicken Wings";
    }

    @Override
    protected void initializeMenuItems() {
        addMenuItem("Honey Garlic", 75, R.id.checkHoneyGarlic);
        addMenuItem("Barbecue", 75, R.id.checkBarbecue);
        addMenuItem("Buffalo", 77, R.id.checkBuffalo);
        addMenuItem("Garlic Parmesan", 75, R.id.checkGarlicParmesan);
        addMenuItem("K-Style", 75, R.id.checkKStyle);
    }
}
