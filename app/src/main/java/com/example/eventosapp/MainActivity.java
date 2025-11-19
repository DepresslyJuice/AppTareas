package com.example.eventosapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnRegistrar, btnListar, btnCambiarEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnListar = findViewById(R.id.btnListar);
        btnCambiarEstado = findViewById(R.id.btnCambiarEstado);

        btnRegistrar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RegistrarTareaActivity.class))
        );

        btnListar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ListarTareasActivity.class))
        );

        btnCambiarEstado.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CambiarEstadoActivity.class))
        );
    }
}
