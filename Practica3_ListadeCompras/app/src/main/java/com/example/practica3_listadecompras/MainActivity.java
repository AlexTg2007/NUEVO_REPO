package com.example.practica3_listadecompras;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import android.view.ContextMenu;
import android.view.MenuItem;
public class MainActivity extends AppCompatActivity {

    @SuppressLint("MissingSuperCall")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        final ArrayList<Item> articulos = new ArrayList<>();
        ShoppingListAdapter adaptador;

       EditText etNombre, etCantidad;
         Spinner spinnerProductos;
         ListView listaView;

        // Imágenes de cada producto (mismo orden que el array "products")
         final int[] iconos = {
                R.drawable.ic_fruit, R.drawable.ic_bread, R.drawable.ic_milk, R.drawable.ic_meat
        };
         String[] nombresProductos;



            // Enlazar las vistas del layout
            etNombre = findViewById(R.id.etName);
            etCantidad = findViewById(R.id.etQuantity);
            spinnerProductos = findViewById(R.id.spinnerProducts);
            listaView = findViewById(R.id.listView);
            Button btnAnadir = findViewById(R.id.btnAdd);

            // Spinner con imágenes (extra)
            nombresProductos = getResources().getStringArray(R.array.products);
            spinnerProductos.setAdapter(
                    new ProductSpinnerAdapter(this, nombresProductos, iconos));
            spinnerProductos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> padre, View vista, int posicion, long id) {
                    etNombre.setText(nombresProductos[posicion]);
                }

                @Override
                public void onNothingSelected(AdapterView<?> padre) { }
            });

            // Lista con el adaptador
            adaptador = new ShoppingListAdapter(this, articulos);
            listaView.setAdapter(adaptador);

            // Botón añadir
            btnAnadir.setOnClickListener(v -> anadirArticulo());

            // Menú contextual al mantener pulsado sobre la lista (extra)
            registerForContextMenu(listaView);
        }

        // Añade un artículo con los datos de los campos
        void anadirArticulo(){
            String nombre = etNombre.getText().toString().trim();
            String textoCantidad = etCantidad.getText().toString().trim();

            if (nombre.isEmpty() || textoCantidad.isEmpty()) {
                Toast.makeText(this, R.string.error_empty, Toast.LENGTH_SHORT).show();
                return;
            }

            int cantidad;
            try {
                cantidad = Integer.parseInt(textoCantidad);
            } catch (NumberFormatException e) {
                Toast.makeText(this, R.string.error_empty, Toast.LENGTH_SHORT).show();
                return;
            }

            int imagen = iconos[spinnerProductos.getSelectedItemPosition()];
            articulos.add(new Item(nombre, cantidad, imagen));
            adaptador.notifyDataSetChanged();
            etCantidad.setText("");
        }

        // Crea el menú contextual
        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
            super.onCreateContextMenu(menu, v, info);
            getMenuInflater().inflate(R.menu.context_menu, menu);
        }

        // Acciones del menú contextual
        @Override
        public boolean onContextItemSelected(MenuItem opcion) {
            int id = opcion.getItemId();

            if (id == R.id.action_add) {
                anadirArticulo();
                return true;
            } else if (id == R.id.action_delete) {
                AdapterView.AdapterContextMenuInfo info =
                        (AdapterView.AdapterContextMenuInfo) opcion.getMenuInfo();
                if (info != null && info.position < articulos.size()) {
                    articulos.remove(info.position);
                    adaptador.notifyDataSetChanged();
                }
                return true;
            }
            return super.onContextItemSelected(opcion);
        }


      }
    }
