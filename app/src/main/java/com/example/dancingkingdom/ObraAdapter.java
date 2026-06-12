package com.example.dancingkingdom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ObraAdapter extends BaseAdapter {

    private final Context context;
    private final List<Integer> imagenes;
    private final List<String> nombres;

    public ObraAdapter(Context context, List<Integer> imagenes, List<String> nombres) {
        this.context = context;
        this.imagenes = imagenes;
        this.nombres = nombres;
    }

    @Override
    public int getCount() {
        return nombres.size();
    }

    @Override
    public Object getItem(int position) {
        return nombres.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        ImageView imagen;
        TextView nombre;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_grilla, parent, false);
            holder = new ViewHolder();
            holder.imagen = convertView.findViewById(R.id.imagen);
            holder.nombre = convertView.findViewById(R.id.nombre);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.imagen.setImageResource(imagenes.get(position));
        holder.nombre.setText(nombres.get(position));

        return convertView;
    }
}
