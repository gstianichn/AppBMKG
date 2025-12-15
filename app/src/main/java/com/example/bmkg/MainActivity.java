package com.example.bmkg;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    TextView tvTanggal, tvWilayah, tvMagnitude, tvKedalaman;
    ImageView imgShakemap;
    Button btnList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvTanggal = findViewById(R.id.tvTanggal);
        tvWilayah = findViewById(R.id.tvWilayah);
        tvMagnitude = findViewById(R.id.tvMagnitude);
        tvKedalaman = findViewById(R.id.tvKedalaman);
        imgShakemap = findViewById(R.id.imgShakemap);
        btnList = findViewById(R.id.btnList);

        btnList.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ListGempaActivity.class);
            startActivity(i);
        });

        loadGempaTerbaru();
    }

    private void loadGempaTerbaru() {
        String url = "https://data.bmkg.go.id/DataMKG/TEWS/autogempa.json";
        ProgressDialog pd = new ProgressDialog(this);
        pd.setMessage("Mengambil data...");
        pd.show();

        StringRequest req = new StringRequest(Request.Method.GET, url,
                response -> {
                    pd.dismiss();
                    try {
                        JSONObject obj = new JSONObject(response);
                        JSONObject info = obj.getJSONObject("Infogempa");
                        JSONObject gempa = info.getJSONObject("gempa");

                        tvTanggal.setText(gempa.optString("Tanggal") + " " + gempa.optString("Jam"));
                        tvWilayah.setText(gempa.optString("Wilayah"));
                        tvMagnitude.setText("M " + gempa.optString("Magnitude"));
                        tvKedalaman.setText("Kedalaman: " + gempa.optString("Kedalaman"));

                        String shakemap = gempa.optString("Shakemap");
                        if (shakemap != null && !shakemap.isEmpty() && !shakemap.equals("-")) {
                            Picasso.get()
                                    .load("https://data.bmkg.go.id/DataMKG/TEWS/" + shakemap)
                                    .placeholder(android.R.color.darker_gray)
                                    .into(imgShakemap);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    pd.dismiss();
                    error.printStackTrace();
                    Toast.makeText(this, "Gagal mengambil data", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(req);
    }
}