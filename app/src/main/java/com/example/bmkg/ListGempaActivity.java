package com.example.bmkg;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.bmkg.adapter.GempaAdapter;
import com.example.bmkg.model.GempaModel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class ListGempaActivity extends AppCompatActivity {

    RecyclerView rv;
    GempaAdapter adapter;
    ArrayList<GempaModel> list = new ArrayList<>();
    String url = "https://data.bmkg.go.id/DataMKG/TEWS/gempaterkini.json"; // default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_gempa);

        rv = findViewById(R.id.rvGempa);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new GempaAdapter(this, list);
        rv.setAdapter(adapter);

        // Jika mau ganti kategori: bisa dikirim lewat Intent atau toolbar menu
        loadGempaList(url);
    }

    private void loadGempaList(String url) {
        ProgressDialog pd = new ProgressDialog(this);
        pd.setMessage("Mengambil data...");
        pd.show();

        StringRequest req = new StringRequest(Request.Method.GET, url,
                response -> {
                    pd.dismiss();
                    try {
                        list.clear();
                        JSONObject obj = new JSONObject(response);
                        JSONObject info = obj.getJSONObject("Infogempa");
                        JSONArray arr = info.getJSONArray("gempa");
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject g = arr.getJSONObject(i);
                            GempaModel m = new GempaModel();
                            m.Tanggal = g.optString("Tanggal");
                            m.Jam = g.optString("Jam");
                            m.Magnitude = g.optString("Magnitude");
                            m.Kedalaman = g.optString("Kedalaman");
                            m.Wilayah = g.optString("Wilayah");
                            m.Coordinates = g.optString("Coordinates");
                            m.Shakemap = g.optString("Shakemap");
                            list.add(m);
                        }
                        adapter.notifyDataSetChanged();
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
