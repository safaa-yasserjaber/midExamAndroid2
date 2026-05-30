package com.example.midexamandroid2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.example.midexamandroid2.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    boolean doubleBackPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        TextWatcher textWatcher = new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start,
                                          int count,
                                          int after) {

            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start,
                                      int before,
                                      int count) {

                validateInputs();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        };

        binding.etEmail.addTextChangedListener(textWatcher);

        binding.etPassword.addTextChangedListener(textWatcher);

        binding.btnLogin.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            ModeActivity.class);

            startActivity(intent);
        });

        getOnBackPressedDispatcher().addCallback(this,
                new OnBackPressedCallback(true) {

                    @Override
                    public void handleOnBackPressed() {

                        if (doubleBackPressed) {

                            finishAffinity();
                            return;
                        }

                        doubleBackPressed = true;

                        Snackbar.make(binding.getRoot(),
                                        "Press back again to exit",
                                        Snackbar.LENGTH_SHORT)
                                .show();

                        new Handler().postDelayed(() ->
                                doubleBackPressed = false, 2000);
                    }
                });
    }

    private void validateInputs() {

        String email =
                binding.etEmail.getText().toString().trim();

        String password =
                binding.etPassword.getText().toString().trim();

        boolean validEmail =
                Patterns.EMAIL_ADDRESS
                        .matcher(email)
                        .matches();

        boolean validPassword =
                password.length() >= 6;

        binding.btnLogin.setEnabled(
                validEmail && validPassword);
    }
}