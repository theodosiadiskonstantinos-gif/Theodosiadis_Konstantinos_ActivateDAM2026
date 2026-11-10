package com.example.sem4_tema;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WebItemAdapter extends ArrayAdapter<WebItem> {

    private ExecutorService executor = Executors.newFixedThreadPool(4);
    private Handler handler = new Handler(Looper.getMainLooper());

    public WebItemAdapter(Context context, ArrayList<WebItem> list) {
        super(context, 0, list);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_web_imagine, parent, false);
        }

        WebItem currentItem = getItem(position);
        TextView tvDesc = convertView.findViewById(R.id.tvRowDescription);
        ImageView ivImage = convertView.findViewById(R.id.ivRowImage);

        if (currentItem != null) {
            tvDesc.setText(currentItem.getDescription());
            ivImage.setImageBitmap(null);

            executor.execute(() -> {
                try {
                    URL url = new URL(currentItem.getImageUrl());
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setDoInput(true);
                    connection.connect();
                    InputStream input = connection.getInputStream();
                    Bitmap myBitmap = BitmapFactory.decodeStream(input);

                    // Send the downloaded image back to the main UI thread
                    handler.post(() -> ivImage.setImageBitmap(myBitmap));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }
        return convertView;
    }
}
