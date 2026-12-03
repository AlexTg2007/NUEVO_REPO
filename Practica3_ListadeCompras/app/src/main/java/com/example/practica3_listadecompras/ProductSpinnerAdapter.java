package com.example.practica3_listadecompras;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

public class ProductSpinnerAdapter extends BaseAdapter implements SpinnerAdapter {
    private final Context contexto;
    private final String[] nombres;
    private final int[] iconos;

    public ProductSpinnerAdapter(Context contexto, String[] nombres, int[] iconos) {
        this.contexto = contexto;
        this.nombres = nombres;
        this.iconos = iconos;
    }

    @Override
    public int getCount() { return nombres.length; }

    @Override
    public Object getItem(int posicion) { return nombres[posicion]; }

    @Override
    public long getItemId(int posicion) { return posicion; }

    // Construye una fila (la usan tanto el ítem seleccionado como el desplegable)
    private View construirVista(int posicion, View vista, ViewGroup padre) {
        if (vista == null) {
            vista = LayoutInflater.from(contexto).inflate(R.layout.spinner_item, padre, false);
        }
        ImageView imagen = vista.findViewById(R.id.imgSpinner);
        TextView texto = vista.findViewById(R.id.tvSpinner);
        imagen.setImageResource(iconos[posicion]);
        texto.setText(nombres[posicion]);
        return vista;
    }

    // Ítem seleccionado (lo que se ve con el spinner cerrado)
    @Override
    public View getView(int posicion, View vista, ViewGroup padre) {
        return construirVista(posicion, vista, padre);
    }

    // Lista desplegable
    @Override
    public View getDropDownView(int posicion, View vista, ViewGroup padre) {
        return construirVista(posicion, vista, padre);
    }

}
