package com.example.holamundologin.data;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AuthRepository {

    private final ApiService apiService = new Retrofit.Builder()
            .baseUrl("https://reqres.in/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService.class);

    public interface AuthCallback {
        void onSuccess(String token);
        void onError(String errorMessage);
    }

    public void login(String email, String password, AuthCallback callback) {
        apiService.login(new LoginRequest(email, password)).enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body().getToken());
                } else {
                    callback.onError("Credenciales inválidas o error de servidor");
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                callback.onError("Error de conexión: " + t.getLocalizedMessage());
            }
        });
    }
}
