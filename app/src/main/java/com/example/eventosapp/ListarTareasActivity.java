package com.example.eventosapp;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.eventosapp.adapter.TareaAdapter;
import com.example.eventosapp.database.DatabaseHelper;
import com.example.eventosapp.model.Estado;
import com.example.eventosapp.model.Tarea;

import java.util.ArrayList;
import java.util.List;

public class ListarTareasActivity extends AppCompatActivity {

    Spinner spinnerFiltroEstado;
    ListView listViewTareas;
    TextView emptyView;
    Button btnVolver;
    DatabaseHelper dbHelper;
    List<Estado> listaEstados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar_tareas);

        dbHelper = new DatabaseHelper(this);
        spinnerFiltroEstado = findViewById(R.id.spinnerFiltroEstado);
        listViewTareas = findViewById(R.id.listViewTareas);
        emptyView = findViewById(R.id.emptyView);
        btnVolver = findViewById(R.id.btnVolver);

        cargarEstados();

        spinnerFiltroEstado.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Estado estadoSeleccionado = (Estado) parent.getItemAtPosition(position);
                cargarTareasPorEstado(estadoSeleccionado.getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                listViewTareas.setVisibility(View.GONE);
                emptyView.setVisibility(View.VISIBLE);
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar las tareas cuando la actividad vuelve a estar visible
        if (spinnerFiltroEstado.getSelectedItem() != null) {
            Estado estadoSeleccionado = (Estado) spinnerFiltroEstado.getSelectedItem();
            cargarTareasPorEstado(estadoSeleccionado.getId());
        }
    }

    private void cargarEstados() {
        listaEstados = new ArrayList<>();
        Cursor cursor = dbHelper.obtenerEstados();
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
        spinnerFiltroEstado.setAdapter(adapter);
    }

    private void cargarTareasPorEstado(int idEstado) {
        Cursor cursor = dbHelper.obtenerTareasPorEstado(idEstado);
        List<Tarea> listaTareas = new ArrayList<>();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Tarea tarea = new Tarea();
                tarea.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id_tarea")));
                tarea.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow("titulo")));
                tarea.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow("descripcion")));
                tarea.setFecha(cursor.getString(cursor.getColumnIndexOrThrow("fecha")));
                tarea.setLugar(cursor.getString(cursor.getColumnIndexOrThrow("lugar")));
                tarea.setIdEstado(cursor.getInt(cursor.getColumnIndexOrThrow("id_estado")));
                listaTareas.add(tarea);
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (listaTareas.isEmpty()) {
            listViewTareas.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            listViewTareas.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
            TareaAdapter adapter = new TareaAdapter(this, listaTareas);
            listViewTareas.setAdapter(adapter);
        }
    }
}
