package com.example.dancingkingdom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Login extends AppCompatActivity {

    EditText usuario, clave;
    TextView registrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        usuario = findViewById(R.id.usuario);
        clave = findViewById(R.id.clave);
        registrar = findViewById(R.id.registrar);

        registrar.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, RegistrarActivity.class);
            startActivity(intent);
        });
    }

    public void login(View v){
        String user = usuario.getText().toString().trim();
        String pass = clave.getText().toString().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Por favor ponga usuario y clave", Toast.LENGTH_SHORT).show();
        } else {
            int criptoClave1 = Constantes.criptoClave1(pass);
            int criptoClave2 = Constantes.criptoClave2(pass);
            int criptoClave3 = Constantes.criptoClave3(pass);

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://dancingkingdom.webcindario.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
            ApiService apiService = retrofit.create(ApiService.class);

            Call<GenericResponse> call = apiService.verificarUsuario(
                    user,
                    criptoClave1,
                    criptoClave2,
                    criptoClave3
            );

            call.enqueue(new Callback<GenericResponse>() {
                @Override
                public void onResponse(Call<GenericResponse> call, Response<GenericResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        GenericResponse respuesta = response.body();
                        if (respuesta.getStatus() == 200) {
                            Toast.makeText(Login.this, "Bienvenido " + user, Toast.LENGTH_LONG).show();
                            Intent intent = new Intent(Login.this, MainActivity.class);
                            startActivity(intent);
                        } else {
                            Toast.makeText(Login.this, "" + respuesta.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    } else {
                        try {
                            String errorJson = response.errorBody().string();
                            GenericResponse res = new Gson().fromJson(errorJson, GenericResponse.class);
                            Toast.makeText(Login.this, "" + res.getMessage(), Toast.LENGTH_LONG).show();
                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(Login.this, "Error en la respuesta del servidor", Toast.LENGTH_LONG).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<GenericResponse> call, Throwable t) {
                    Toast.makeText(Login.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
}
