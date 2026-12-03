
package com.example.crearunalistadelacompra;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    Context contexto;
    ArrayList<Item> lista;

    public ShoppingListAdapter(Context contexto, ArrayList<Item> lista) {
        this.contexto = contexto;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int posicion) {
        return lista.get(posicion);
    }

    @Override
    public long getItemId(int posicion) {
        return posicion;
    }

    @Override
    public View getView(int posicion, View convertView, ViewGroup parent) {

        convertView = LayoutInflater.from(contexto).inflate(R.layout.item_shopping, parent, false);

        Item item = lista.get(posicion);

        ImageView imagen = convertView.findViewById(R.id.imgProducto);
        TextView nombre = convertView.findViewById(R.id.txtNombre);
        TextView cantidad = convertView.findViewById(R.id.txtCantidad);
        Button eliminar = convertView.findViewById(R.id.btnEliminar);
        imagen.setImageResource(item.getImagenId());
        nombre.setText(item.getNombre());
        cantidad.setText("Cantidad: " + item.getCantidad());

        eliminar.setOnClickListener(v -> {
            lista.remove(posicion);
            notifyDataSetChanged();
        });

        return convertView;
    }
}
