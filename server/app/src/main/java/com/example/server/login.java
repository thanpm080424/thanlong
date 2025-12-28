package com.example.server;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.server.api.API;

public class login extends AppCompatActivity {

    private EditText edtUsername, edtPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edtUsername.getText().toString().trim();
                String password = edtPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(login.this, "Vui lòng nhập đầy đủ", Toast.LENGTH_SHORT).show();
                    return;
                }

                doLogin(username, password);
            }
        });
    }

    private void doLogin(String username, String password) {
        RequestQueue requestQueue = Volley.newRequestQueue(login.this);

        // ⭐ Build URL với GET params
        String url = API.LOGIN + "?username=" + username + "&password=" + password;

        Response.Listener<String> stringListener = new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {
                // ⭐ Debug: Xem response
                Toast.makeText(login.this, "Response: " + s, Toast.LENGTH_SHORT).show();

                // ⭐ Kiểm tra response (có thể là {"status":"success"} hoặc đơn giản chỉ cần không lỗi)
                if (s != null && !s.contains("error") && !s.contains("fail")) {
                    Toast.makeText(login.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(login.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(login.this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show();
                }
            }
        };

        Response.ErrorListener errorListener = new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Toast.makeText(login.this, "Lỗi: " + volleyError.toString(), Toast.LENGTH_SHORT).show();
            }
        };

        // ⭐ GET request (KHÔNG phải POST!)
        StringRequest request = new StringRequest(Request.Method.GET, url, stringListener, errorListener);
        requestQueue.add(request);
    }
}