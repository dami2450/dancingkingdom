package com.example.dancingkingdom;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RegistrarActivity extends AppCompatActivity {

    EditText nombre, apellido, clave;
    Spinner rol;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar);

        nombre = findViewById(R.id.nombre);
        apellido = findViewById(R.id.apellido);
        clave = findViewById(R.id.claveRegistrar);
        rol = findViewById(R.id.rol);

        String[] roles = {"publico", "actor", "director"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                roles
        );
        rol.setAdapter(adapter);
    }

    public void registrar(View v){
        String nombreRegistrar = nombre.getText().toString().trim();
        String apellidoRegistrar = apellido.getText().toString().trim();
        String claveRegistrar = clave.getText().toString().trim();
        String rolRegistrar = rol.getSelectedItem().toString();
        int criptoClave1 = Constantes.criptoClave1(claveRegistrar);
        int criptoClave2 = Constantes.criptoClave2(claveRegistrar);
        int criptoClave3 = Constantes.criptoClave3(claveRegistrar);

        if (nombreRegistrar.isEmpty() || apellidoRegistrar.isEmpty() || claveRegistrar.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
        } else {
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://dancingkingdom.webcindario.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            ApiService apiService = retrofit.create(ApiService.class);

            Call<GenericResponse> call = apiService.insertarUsuario(
                    nombreRegistrar,
                    apellidoRegistrar,
                    rolRegistrar,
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
                            Toast.makeText(RegistrarActivity.this, "Usuario registrado exitosamente", Toast.LENGTH_LONG).show();
                            finish();
                        } else {
                            Toast.makeText(RegistrarActivity.this, "" + respuesta.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    } else {
                        try {
                            String errorJson = response.errorBody().string();
                            GenericResponse res = new Gson().fromJson(errorJson, GenericResponse.class);
                            Toast.makeText(RegistrarActivity.this, "" + res.getMessage(), Toast.LENGTH_LONG).show();
                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(RegistrarActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_LONG).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<GenericResponse> call, Throwable t) {
                    Toast.makeText(RegistrarActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
}
