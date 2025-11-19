package com.example.eventosapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.eventosapp.database.DatabaseHelper;
import com.example.eventosapp.model.Estado;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class RegistrarTareaActivity extends AppCompatActivity {

    EditText edtTitulo, edtDescripcion, edtLugar, edtFecha, edtHora;
    Spinner spinnerEstados;
    Button btnGuardar, btnVolver;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_tarea);

        dbHelper = new DatabaseHelper(this);

        edtTitulo = findViewById(R.id.edtTitulo);
        edtDescripcion = findViewById(R.id.edtDescripcion);
        edtLugar = findViewById(R.id.edtLugar);
        edtFecha = findViewById(R.id.edtFecha);
        edtHora = findViewById(R.id.edtHora);
        spinnerEstados = findViewById(R.id.spinnerEstados);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVolver = findViewById(R.id.btnVolver);

        cargarEstados();

        edtFecha.setOnClickListener(v -> mostrarDatePicker());
        edtHora.setOnClickListener(v -> mostrarTimePicker());

        btnGuardar.setOnClickListener(v -> guardarTarea());
        btnVolver.setOnClickListener(v -> finish());
    }

    private void cargarEstados() {
        List<Estado> estados = new ArrayList<>();
        Cursor cursor = dbHelper.obtenerEstados();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                Estado estado = new Estado();
                estado.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id_estado")));
                estado.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
                estados.add(estado);
            } while (cursor.moveToNext());
            cursor.close();
        }

        ArrayAdapter<Estado> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, estados);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEstados.setAdapter(adapter);
    }

    private void mostrarDatePicker() {
        final Calendar c = Calendar.getInstance();
        int anio = c.get(Calendar.YEAR);
        int mes = c.get(Calendar.MONTH);
        int dia = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, monthOfYear, dayOfMonth) ->
                        edtFecha.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year), anio, mes, dia);
        datePickerDialog.show();
    }

    private void mostrarTimePicker() {
        final Calendar c = Calendar.getInstance();
        int hora = c.get(Calendar.HOUR_OF_DAY);
        int minuto = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) ->
                        edtHora.setText(hourOfDay + ":" + minute), hora, minuto, false);
        timePickerDialog.show();
    }

    private void guardarTarea() {
        String titulo = edtTitulo.getText().toString();
        String descripcion = edtDescripcion.getText().toString();
        String lugar = edtLugar.getText().toString();
        String fecha = edtFecha.getText().toString();
        String hora = edtHora.getText().toString();

        if (spinnerEstados.getSelectedItem() == null) {
            Toast.makeText(this, "No hay estados disponibles para asignar", Toast.LENGTH_SHORT).show();
            return;
        }
        Estado estadoSeleccionado = (Estado) spinnerEstados.getSelectedItem();
        int idEstado = estadoSeleccionado.getId();

        if (titulo.isEmpty() || descripcion.isEmpty() || lugar.isEmpty() || fecha.isEmpty() || hora.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean insertado = dbHelper.insertarTarea(titulo, fecha, hora, descripcion, lugar, idEstado);

        if (insertado) {
            Toast.makeText(this, "Tarea guardada", Toast.LENGTH_SHORT).show();
            finish(); // Cierra la actividad y vuelve a la anterior
        } else {
            Toast.makeText(this, "Error al guardar la tarea", Toast.LENGTH_SHORT).show();
        }
    }
}
