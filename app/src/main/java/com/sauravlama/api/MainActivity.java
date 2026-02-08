package com.sauravlama.api;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText etTitle, etBody, etUserId;
    Button btnSubmit, btnView;

    String URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.etTitle);
        etBody = findViewById(R.id.etBody);
        etUserId = findViewById(R.id.etUserId);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnView = findViewById(R.id.btnView);

        btnSubmit.setOnClickListener(v -> createPost());
        btnView.setOnClickListener(v ->
                startActivity(new Intent(this, PostListActivity.class)));
    }

    private void createPost() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JSONObject json = new JSONObject();
        try {
            json.put("title", etTitle.getText().toString());
            json.put("body", etBody.getText().toString());
            json.put("userId", Integer.parseInt(etUserId.getText().toString()));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST, URL, json,
                response -> Toast.makeText(this,
                        "Post Created!\nID: " + response.optInt("id"),
                        Toast.LENGTH_LONG).show(),
                error -> Toast.makeText(this,
                        "Error: " + error.getMessage(),
                        Toast.LENGTH_LONG).show()
        );

        queue.add(request);
    }
}
