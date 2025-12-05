package com.example.firebaseauth;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class CreateAccount extends AppCompatActivity {

    EditText emailET;
    EditText passwordET;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);

        emailET = findViewById(R.id.emailEditTextFP);
        passwordET = findViewById(R.id.passwordEditTextFP);
        mAuth = FirebaseAuth.getInstance();
    }
    public void AlreadyHave (View vvv){
        Intent create = new Intent(CreateAccount.this, MainActivity.class);
        startActivity(create);
    }

    public void Created (View vvy) {
        String email = emailET.getText().toString();
        String password = passwordET.getText().toString();
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                        startActivity( new Intent(CreateAccount.this, MainActivity.class));
                    } else {
                        Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}