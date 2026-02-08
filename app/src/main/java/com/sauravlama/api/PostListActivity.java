package com.sauravlama.api;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;

public class PostListActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<Post> postList = new ArrayList<>();
    PostAdapter adapter;

    String URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_list);

        listView = findViewById(R.id.listView);
        adapter = new PostAdapter(this, postList);
        listView.setAdapter(adapter);

        fetchPosts();
    }

    private void fetchPosts() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET, URL, null,
                response -> {
                    postList.clear();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject obj = response.getJSONObject(i);
                            Post post = new Post();
                            post.id = obj.getInt("id");
                            post.userId = obj.getInt("userId");
                            post.title = obj.getString("title");
                            post.body = obj.getString("body");
                            postList.add(post);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    adapter.notifyDataSetChanged();
                },
                error -> Toast.makeText(this,
                        "Failed to load posts",
                        Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
