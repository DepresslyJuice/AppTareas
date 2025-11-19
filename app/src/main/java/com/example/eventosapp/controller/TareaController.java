package com.example.eventosapp.controller;

import android.content.Context;
import android.database.Cursor;

import com.example.eventosapp.database.DatabaseHelper;
import com.example.eventosapp.model.Estado;

import java.util.ArrayList;
import java.util.List;

public class TareaController {

    private DatabaseHelper dbHelper;

    public TareaController(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // ============================================================
    // 1. AGREGAR TAREA
    // ============================================================
    public boolean agregarTarea(String titulo, String fecha, String hora,
                                String descripcion, String lugar, int idEstado) {

        // Validaciones
        if (titulo == null || titulo.isEmpty() ||
                fecha == null || fecha.isEmpty() ||
                hora == null || hora.isEmpty() ||
                descripcion == null || descripcion.isEmpty() ||
                lugar == null || lugar.isEmpty()) {

            throw new IllegalArgumentException("Todos los campos son obligatorios");
        }

        if (idEstado <= 0) {
            throw new IllegalArgumentException("El estado seleccionado no es válido");
        }

        // Llamamos al método del DatabaseHelper
        return dbHelper.insertarTarea(titulo, fecha, hora, descripcion, lugar, idEstado);
    }

    // ============================================================
    // 2. ACTUALIZAR ESTADO DE UNA TAREA
    // ============================================================
    public boolean actualizarEstado(int idTarea, int nuevoEstado) {

        if (idTarea <= 0) {
            throw new IllegalArgumentException("ID de tarea inválido");
        }

        if (nuevoEstado <= 0) {
            throw new IllegalArgumentException("El nuevo estado es inválido");
        }

        return dbHelper.actualizarEstado(idTarea, nuevoEstado);
    }

    // ============================================================
    // 3. LISTAR TAREAS POR ESTADO
    // ============================================================
    public android.database.Cursor listarTareasPorEstado(int idEstado) {

        if (idEstado <= 0) {
            throw new IllegalArgumentException("ID de estado inválido");
        }

        return dbHelper.obtenerTareasPorEstado(idEstado);
    }

    // ============================================================
    // 4. OBTENER TODAS LAS TAREAS
    // (opcional pero útil)
    // ============================================================
    public android.database.Cursor obtenerTodasLasTareas() {
        return dbHelper.obtenerTodasLasTareas();
    }

    public List<Estado> obtenerEstados() {

        Cursor cursor = dbHelper.obtenerEstados();
        List<Estado> lista = new ArrayList<>();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id_estado"));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
                lista.add(new Estado(id, nombre));
            } while (cursor.moveToNext());
        }

        return lista;
    }

}
