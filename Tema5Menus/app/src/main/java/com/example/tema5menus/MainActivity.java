package com.example.tema5menus;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Menú de la barra superior
        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        toolbar.setTitle("Tema 5 Menus: Context Menu");
        toolbar.inflateMenu(R.menu.context_menu);
        toolbar.setOnMenuItemClickListener(item -> mostrarToast(item.getItemId()));

        // Menú contextual del TextView
        TextView etiqueta = findViewById(R.id.textview);
        registerForContextMenu(etiqueta);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        return mostrarToast(item.getItemId()) || super.onContextItemSelected(item);
    }

    private boolean mostrarToast(int id) {
        if (id == R.id.action_settings) {
            Toast.makeText(this, "Abrir Configuración", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.action_help) {
            Toast.makeText(this, "Abrir Ayuda", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.exit) {
            Toast.makeText(this, "Le damos al botón salir", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.action_refrescar) {
            Toast.makeText(this, "Refrescando...", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.action_ajustes) {
            Toast.makeText(this, "Abrir Ajustes", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.action_info) {
            Toast.makeText(this, "Información", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.action_acercade) {
            Toast.makeText(this, "Acerca de", Toast.LENGTH_SHORT).show();
        } else {
            return false;
        }
        return true;
    }
}