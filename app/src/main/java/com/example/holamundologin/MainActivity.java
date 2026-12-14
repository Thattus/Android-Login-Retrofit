package com.example.holamundologin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.holamundologin.databinding.ActivityMainBinding;
import com.example.holamundologin.viewmodel.AuthViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private AuthViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        setupObservers();

        binding.btnLogin.setOnClickListener(v -> attemptLogin());
    }

    private void setupObservers() {
        viewModel.getIsLoading().observe(this, this::setLoading);

        viewModel.getTokenResult().observe(this, token -> {
            if (token != null) {
                String email = binding.etUsername.getText().toString().trim();
                Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
                intent.putExtra("user_email", email);
                intent.putExtra("auth_token", token);
                startActivity(intent);
                finish();
            }
        });

        viewModel.getErrorMessage().observe(this, errorMessage -> {
            if (errorMessage != null) {
                Toast.makeText(MainActivity.this, errorMessage, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void attemptLogin() {
        String email = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        viewModel.login(email, password);
    }

    private void setLoading(boolean isLoading) {
        binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        binding.btnLogin.setEnabled(!isLoading);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
