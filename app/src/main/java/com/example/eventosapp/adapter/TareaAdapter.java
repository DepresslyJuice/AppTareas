package com.example.eventosapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.eventosapp.R;
import com.example.eventosapp.model.Tarea;

import java.util.List;

public class TareaAdapter extends ArrayAdapter<Tarea> {

    public TareaAdapter(@NonNull Context context, @NonNull List<Tarea> tareas) {
        super(context, 0, tareas);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Obtener la tarea para esta posición
        Tarea tarea = getItem(position);

        // Comprobar si se está reutilizando una vista existente, de lo contrario, inflarla
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_tarea, parent, false);
        }

        // Obtener las vistas del layout
        TextView txtTitulo = convertView.findViewById(R.id.txtTitulo);
        TextView txtDescripcion = convertView.findViewById(R.id.txtDescripcion);
        TextView txtFechaLugar = convertView.findViewById(R.id.txtFechaLugar);

        // Poblar los datos en la vista de plantilla usando el objeto de tarea
        if (tarea != null) {
            txtTitulo.setText(tarea.getTitulo());
            txtDescripcion.setText(tarea.getDescripcion());
            String fechaLugar = tarea.getFecha() + " - " + tarea.getLugar();
            txtFechaLugar.setText(fechaLugar);
        }

        // Devolver la vista completa para mostrarla en pantallaa
        return convertView;
    }
}
