
package com.example.crearunalistadelacompra; // paquete

import android.os.Bundle; // importar bundle
import android.view.View; // importar vista
import android.widget.ArrayAdapter; // importar adaptador de spinner
import android.widget.Button; // importar boton
import android.widget.EditText; // importar campos de texto
import android.widget.ListView; // importar lista
import android.widget.Spinner; // importar desplegable
import android.widget.Toast; // importar mensajes

import androidx.appcompat.app.AppCompatActivity; // importar actividad

import java.util.ArrayList; // importar listas

public class MainActivity extends AppCompatActivity { // actividad principal

    EditText edtNombre; // campo nombre
    EditText edtCantidad; // campo cantidad
    Spinner spProductos; // desplegable productos
    Button btnAgregar; // boton añadir
    ListView listaCompra; // lista de compra

    ArrayList<Item> listaItems = new ArrayList<>(); // lista de productos añadidos
    ShoppingListAdapter adapter; // adaptador personalizado

    String[] nombresProductos = { // PRODUCTOS QUE PUEDES CAMBIAR
            "Leche",
            "queso",
            "yogurt",
            "vaca"
    };

    int[] imagenesProductos = { // IMAGENES QUE PUEDES CAMBIAR
            R.drawable.leche,
            R.drawable.queso,
            R.drawable.yogurt,
            R.drawable.vaca,

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) { // inicio actividad
        super.onCreate(savedInstanceState); // llamar actividad padre
        setContentView(R.layout.activity_main); // cargar pantalla

        edtNombre = findViewById(R.id.edtNombre); // conectar nombre
        edtCantidad = findViewById(R.id.edtCantidad); // conectar cantidad
        spProductos = findViewById(R.id.spProductos); // conectar spinner
        btnAgregar = findViewById(R.id.btnAgregar); // conectar boton
        listaCompra = findViewById(R.id.listaCompra); // conectar lista

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, nombresProductos); // crear spinner
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // diseño desplegable
        spProductos.setAdapter(spinnerAdapter); // asignar spinner

        adapter = new ShoppingListAdapter(this, listaItems); // crear adaptador
        listaCompra.setAdapter(adapter); // conectar lista

        btnAgregar.setOnClickListener(v -> { // pulsar añadir

            String nombre = edtNombre.getText().toString(); // obtener nombre
            String cantidad = edtCantidad.getText().toString(); // obtener cantidad

            if (nombre.isEmpty() || cantidad.isEmpty()) { // comprobar campos
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show(); // mostrar aviso
                return; // salir
            }

            int posicion = spProductos.getSelectedItemPosition(); // obtener seleccion
            int imagen = imagenesProductos[posicion]; // obtener imagen

            Item item = new Item(nombre, cantidad, imagen); // crear producto
            listaItems.add(item); // añadir a lista

            adapter.notifyDataSetChanged(); // actualizar pantalla

            edtNombre.setText(""); // limpiar nombre
            edtCantidad.setText(""); // limpiar cantidad

        });
    }
}
