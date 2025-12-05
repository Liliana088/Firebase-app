package com.example.firebaseauth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    EditText emaillET;
    EditText passworddET;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emaillET = findViewById(R.id.emailLogin);
        passworddET = findViewById(R.id.passwordLogin);
        mAuth = FirebaseAuth.getInstance();
    }


    public void ForgotPass(View v) {
        Intent forgot = new Intent(MainActivity.this, ForgotPassword.class);
        startActivity(forgot);
    }

    public void Create(View vvv) {
        Intent create = new Intent(MainActivity.this, CreateAccount.class);
        startActivity(create);
    }

    public void ChangeScreen(View view) {
        String email = emaillET.getText().toString();
        String password = passworddET.getText().toString();
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task ->

                {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
                        startActivity( new Intent(MainActivity.this, HomeScreen.class));
                    } else {
                        Toast.makeText(this, "Login Failed: " + task.getException().getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}