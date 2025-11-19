package com.example.eventosapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.eventosapp.database.DatabaseHelper;
import com.example.eventosapp.model.Estado;
import com.example.eventosapp.model.Tarea;

import java.util.ArrayList;
import java.util.List;

public class CambiarEstadoActivity extends AppCompatActivity {

    Spinner spinnerTareas, spinnerNuevosEstados;
    Button btnActualizarEstado, btnVolver;
    DatabaseHelper dbHelper;
    List<Tarea> listaTareas;
    List<Estado> listaEstados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambiar_estado);

        dbHelper = new DatabaseHelper(this);
        spinnerTareas = findViewById(R.id.spinnerTareas);
        spinnerNuevosEstados = findViewById(R.id.spinnerNuevosEstados);
        btnActualizarEstado = findViewById(R.id.btnActualizarEstado);
        btnVolver = findViewById(R.id.btnVolver);

        cargarTareas();
        cargarEstados();

        btnActualizarEstado.setOnClickListener(v -> actualizarEstadoTarea());
        btnVolver.setOnClickListener(v -> finish());
    }

    private void cargarTareas() {
        Cursor cursor = dbHelper.obtenerTodasLasTareas();
        listaTareas = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                Tarea tarea = new Tarea();
                tarea.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id_tarea")));
                tarea.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow("titulo")));
                // También podrías cargar otros datos si fueran necesarios
                listaTareas.add(tarea);
            } while (cursor.moveToNext());
            cursor.close();
        }

        ArrayAdapter<Tarea> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaTareas);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTareas.setAdapter(adapter);
    }

    private void cargarEstados() {
        Cursor cursor = dbHelper.obtenerEstados();
        listaEstados = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                Estado estado = new Estado();
                estado.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id_estado")));
                estado.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
                listaEstados.add(estado);
            } while (cursor.moveToNext());
            cursor.close();
        }
        ArrayAdapter<Estado> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaEstados);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNuevosEstados.setAdapter(adapter);
    }

    private void actualizarEstadoTarea() {
        if (spinnerTareas.getSelectedItem() == null) {
            Toast.makeText(this, "No hay tareas para actualizar", Toast.LENGTH_SHORT).show();
            return;
        }

        if (spinnerNuevosEstados.getSelectedItem() == null) {
            Toast.makeText(this, "No hay estados para seleccionar", Toast.LENGTH_SHORT).show();
            return;
        }

        Tarea tareaSeleccionada = (Tarea) spinnerTareas.getSelectedItem();
        Estado estadoSeleccionado = (Estado) spinnerNuevosEstados.getSelectedItem();

        boolean actualizado = dbHelper.actualizarEstado(tareaSeleccionada.getId(), estadoSeleccionado.getId());

        if (actualizado) {
            Toast.makeText(this, "Estado de la tarea actualizado", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al actualizar el estado", Toast.LENGTH_SHORT).show();
        }
    }
}
