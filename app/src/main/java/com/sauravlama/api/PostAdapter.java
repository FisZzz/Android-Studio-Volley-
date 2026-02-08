package com.sauravlama.api;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class PostAdapter extends ArrayAdapter<Post> {

    public PostAdapter(Context context, ArrayList<Post> posts) {
        super(context, 0, posts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_post, parent, false);
        }

        Post post = getItem(position);

        ((TextView) convertView.findViewById(R.id.tvTitle))
                .setText(post.title);

        ((TextView) convertView.findViewById(R.id.tvBody))
                .setText(post.body);

        ((TextView) convertView.findViewById(R.id.tvUserId))
                .setText("User ID: " + post.userId);

        return convertView;
    }
}
