package com.freehzaix.to_do_app;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etEmail = findViewById(R.id.etRegEmail);
        EditText etPass = findViewById(R.id.etRegPassword);
        EditText etConfirm = findViewById(R.id.etRegConfirmPassword);
        Button btnSignUp = findViewById(R.id.btnRegister);
        TextView tvLogin = findViewById(R.id.tvBackToLogin);

        btnSignUp.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass = etPass.getText().toString().trim();
            String confirm = etConfirm.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Invalid Email");
                return;
            }

            if (pass.length() < 6) {
                etPass.setError("Password too short");
                return;
            }

            if (!pass.equals(confirm)) {
                etConfirm.setError("Passwords do not match!");
                return;
            }

            // في حال النجاح
            Toast.makeText(this, "Account Created Successfully!", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        tvLogin.setOnClickListener(v -> finish()); // يعود لصفحة الدخول
    }
}
