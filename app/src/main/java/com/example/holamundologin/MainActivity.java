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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        AuthViewModel viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        viewModel.getIsLoading().observe(this, isLoading -> {
            binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            binding.btnLogin.setEnabled(!isLoading);
        });

        viewModel.getTokenResult().observe(this, token -> {
            if (token != null) {
                Intent intent = new Intent(this, WelcomeActivity.class)
                        .putExtra("user_email", binding.etUsername.getText().toString().trim())
                        .putExtra("auth_token", token);
                startActivity(intent);
                finish();
            }
        });

        viewModel.getErrorMessage().observe(this, error -> {
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show();
            }
        });

        binding.btnLogin.setOnClickListener(v -> viewModel.login(
                binding.etUsername.getText().toString(),
                binding.etPassword.getText().toString()
        ));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
