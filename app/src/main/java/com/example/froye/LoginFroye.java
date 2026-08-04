package com.example.froye;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class LoginFroye extends AppCompatActivity {

    private EditText emailInput, passwordInput;
    private CheckBox showPasswordCheckbox;
    private Button signInButton;
    private TextView forgotPassword, signUpText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.loginfroye);

        // Initialize views
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        showPasswordCheckbox = findViewById(R.id.showPasswordCheckbox);
        signInButton = findViewById(R.id.signInButton);
        forgotPassword = findViewById(R.id.forgotPassword);
        signUpText = findViewById(R.id.signUpText);

        // Show/Hide Password functionality
        showPasswordCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // Show password
                    passwordInput.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                } else {
                    // Hide password
                    passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                }
                // Move cursor to end of text
                passwordInput.setSelection(passwordInput.getText().length());
            }
        });

        // Sign In Button Click
        signInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();

                // Simple validation
                if (email.isEmpty()) {
                    Toast.makeText(LoginFroye.this, "Please enter your email", Toast.LENGTH_LONG).show();
                    return;
                }

                if (password.isEmpty()) {
                    Toast.makeText(LoginFroye.this, "Please enter your password", Toast.LENGTH_LONG).show();
                    return;
                }

                // Check credentials (replace with your actual authentication logic)
                if (email.equals("froye") && password.equals("JValdoria")) {
                    Toast.makeText(LoginFroye.this, "LOGIN SUCCESSFUL", Toast.LENGTH_LONG).show();

                    // Navigate to MainActivity
                    Intent intent = new Intent(LoginFroye.this, MainActivity.class);
                    startActivity(intent);
                    finish(); // Close login activity
                } else {
                    Toast.makeText(LoginFroye.this, "LOGIN FAILED - Invalid Input", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Forgot Password Click
        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginFroye.this, "Forgot Password feature coming soon!", Toast.LENGTH_LONG).show();
            }
        });

        // Sign Up Click
        signUpText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginFroye.this, "Sign Up feature coming soon!", Toast.LENGTH_LONG).show();
            }
        });
    }
}

