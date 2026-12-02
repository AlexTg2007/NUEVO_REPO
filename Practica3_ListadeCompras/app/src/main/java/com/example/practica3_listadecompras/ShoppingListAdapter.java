package com.example.practica3_listadecompras;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;



    public class ShoppingListAdapter extends BaseAdapter {
        private final Context context;
        private final List<Item> items;

        public ShoppingListAdapter(Context context, List<Item> items) {
            this.context = context;
            this.items = items;
        }

        @Override
        public int getCount() { return items.size(); }

        @Override
        public Item getItem(int position) { return items.get(position); }

        @Override
        public long getItemId(int position) { return position; }

        private static class ViewHolder {
            ImageView image;
            TextView name;
            TextView quantity;
            Button delete;
        }

        @Override
        public View getView(final int position, View convertView, ViewGroup parent) {
            ViewHolder h;
            if (convertView == null) {
                convertView = LayoutInflater.from(context)
                        .inflate(R.layout.item_shopping, parent, false);
                h = new ViewHolder();
                h.image = convertView.findViewById(R.id.imgItem);
                h.name = convertView.findViewById(R.id.tvName);
                h.quantity = convertView.findViewById(R.id.tvQuantity);
                h.delete = convertView.findViewById(R.id.btnDelete);
                convertView.setTag(h);
            } else {
                h = (ViewHolder) convertView.getTag();
            }

            Item item = items.get(position);
            h.image.setImageResource(item.getImagenResId());
            h.name.setText(item.getNombre());
            h.quantity.setText(context.getString(R.string.quantity_format, item.getCantidad()));

            h.delete.setOnClickListener(v -> {
                items.remove(position);
                notifyDataSetChanged();
            });

            return convertView;
        }
    }

