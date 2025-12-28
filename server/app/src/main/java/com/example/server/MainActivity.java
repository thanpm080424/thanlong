package com.example.server;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.server.api.API;
import com.example.server.model.XeCu;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<XeCu> danhSach;
    private ArrayAdapter<XeCu> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTitle("DANH SÁCH XE CŨ");

        listView = findViewById(R.id.listView);

        danhSach = new ArrayList<>();
        adapter = new ArrayAdapter<>(MainActivity.this,
                android.R.layout.simple_list_item_1, danhSach);
        listView.setAdapter(adapter);

        loadData();
    }

    private void loadData() {
        RequestQueue requestQueue = Volley.newRequestQueue(MainActivity.this);

        Response.Listener<String> stringListener = new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {
                danhSach.clear();

                // ⭐ Debug: Hiển thị response
                Toast.makeText(MainActivity.this, "Đã nhận dữ liệu", Toast.LENGTH_SHORT).show();

                try {
                    // ⭐ Parse JSON
                    JSONObject jsonObject = new JSONObject(s);
                    JSONArray jsonArray = jsonObject.getJSONArray("DS_XE_CU");

                    // ⭐ Duyệt qua từng xe
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject json = jsonArray.getJSONObject(i);

                        String bienSo = json.getString("BIEN_SO");
                        String tenXe = json.getString("TEN_XE");
                        String giaBan = json.getString("GIA_BAN");

                        XeCu xeCu = new XeCu(bienSo, tenXe, giaBan);
                        danhSach.add(xeCu);
                    }

                    adapter.notifyDataSetChanged();

                    Toast.makeText(MainActivity.this,
                            "Tải thành công " + danhSach.size() + " xe",
                            Toast.LENGTH_SHORT).show();

                } catch (JSONException e) {
                    // ⭐ Nếu lỗi, hiển thị toàn bộ response
                    Toast.makeText(MainActivity.this,
                            "Lỗi parse: " + s,
                            Toast.LENGTH_LONG).show();
                }
            }
        };

        Response.ErrorListener errorListener = new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Toast.makeText(MainActivity.this,
                        "Lỗi kết nối: " + volleyError.toString(),
                        Toast.LENGTH_SHORT).show();
            }
        };

        // ⭐ GET request
        StringRequest request = new StringRequest(Request.Method.GET,
                API.GET_ALL, stringListener, errorListener);

        requestQueue.add(request);
    }
}