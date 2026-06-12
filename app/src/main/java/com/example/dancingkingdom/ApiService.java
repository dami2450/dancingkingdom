package com.example.dancingkingdom;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    @POST("insertar_usuario.php")
    Call<GenericResponse> insertarUsuario(
            @Query("nombre") String nombre,
            @Query("apellido") String apellido,
            @Query("rol") String rol,
            @Query("criptoClave1") int criptoClave1,
            @Query("criptoClave2") int criptoClave2,
            @Query("criptoClave3") int criptoClave3
    );

    @POST("verificar_usuario.php")
    Call<GenericResponse> verificarUsuario(
            @Query("nombre") String nombre,
            @Query("cripto_clave_a") int criptoClave1,
            @Query("cripto_clave_b") int criptoClave2,
            @Query("cripto_clave_c") int criptoClave3
    );
}
