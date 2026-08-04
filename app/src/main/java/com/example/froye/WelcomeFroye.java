package com.example.froye;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeFroye extends AppCompatActivity {

    private Button welcomeSignInButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.welcomefroye);

        welcomeSignInButton = findViewById(R.id.welcomeSignInButton);

        welcomeSignInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Login Activity
                Intent intent = new Intent(WelcomeFroye.this, LoginFroye.class);
                startActivity(intent);
            }
        });
    }
}