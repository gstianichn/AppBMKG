package com.example.bmkg.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bmkg.MapsActivity;
import com.example.bmkg.R;
import com.example.bmkg.model.GempaModel;

import java.util.ArrayList;

public class GempaAdapter extends RecyclerView.Adapter<GempaAdapter.Holder> {

    Context ctx;
    ArrayList<GempaModel> list;

    public GempaAdapter(Context ctx, ArrayList<GempaModel> list) {
        this.ctx = ctx;
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.item_gempa, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        GempaModel g = list.get(position);
        holder.tvMag.setText("M " + g.Magnitude);
        holder.tvWilayah.setText(g.Wilayah);
        holder.tvTanggal.setText(g.Tanggal + " " + g.Jam);

        holder.itemView.setOnClickListener(v -> {
            // parse coordinates "lat, lon"
            String coords = g.Coordinates != null ? g.Coordinates : "";
            double lat = 0, lon = 0;
            try {
                String[] parts = coords.split(",");
                lat = Double.parseDouble(parts[0].trim());
                lon = Double.parseDouble(parts[1].trim());
            } catch (Exception ignored) {}

            Intent i = new Intent(ctx, MapsActivity.class);
            i.putExtra("lat", lat);
            i.putExtra("lon", lon);
            i.putExtra("wilayah", g.Wilayah);
            ctx.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView tvMag, tvWilayah, tvTanggal;
        public Holder(@NonNull View v) {
            super(v);
            tvMag = v.findViewById(R.id.tvItemMagnitude);
            tvWilayah = v.findViewById(R.id.tvItemWilayah);
            tvTanggal = v.findViewById(R.id.tvItemTanggal);
        }
    }
}
