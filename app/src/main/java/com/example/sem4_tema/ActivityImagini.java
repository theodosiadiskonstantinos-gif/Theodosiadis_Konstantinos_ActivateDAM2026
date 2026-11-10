package com.example.sem4_tema;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ActivityImagini extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_imagini);

        ListView lvWebItems = findViewById(R.id.lvWebItems);
        ArrayList<WebItem> webItemsList = new ArrayList<>();

        webItemsList.add(new WebItem(
                "Mr Beast",
                "https://upload.wikimedia.org/wikipedia/commons/c/ce/MrBeast_2023_%28cropped%29.jpg",
                "https://en.wikipedia.org/wiki/MrBeast"
        ));
        webItemsList.add(new WebItem(
                "TikTok logo",
                "https://img.magnific.com/premium-vector/tiktok-icon-social-media-tiktok-destination-shortform-mobile-videos-tik-tok-social-network_944081-171.jpg",
                "https://en.wikipedia.org/wiki/TikTok"
        ));
        webItemsList.add(new WebItem(
                "Khaby Lame",
                "https://wallpapercat.com/w/full/7/1/7/20238-1920x1080-desktop-full-hd-khaby-lame-wallpaper-photo.jpg",
                "https://en.wikipedia.org/wiki/Khaby_Lame"
        ));
        webItemsList.add(new WebItem(
                "Football",
                "https://thumbs.dreamstime.com/b/trionda-ball-fifa-world-football-championship-toronto-canada-june-rests-vibrant-green-grass-field-460253668.jpg",
                "https://en.wikipedia.org/wiki/Association_football"
        ));
        webItemsList.add(new WebItem(
                "Gym",
                "https://images.pexels.com/photos/6628962/pexels-photo-6628962.jpeg",
                "https://en.wikipedia.org/wiki/Health_club"
        ));

        WebItemAdapter adapter = new WebItemAdapter(this, webItemsList);
        lvWebItems.setAdapter(adapter);

        lvWebItems.setOnItemClickListener((parent, view, position, id) -> {
            WebItem clickedItem = webItemsList.get(position);
            Intent intent = new Intent(ActivityImagini.this, ActivityWebView.class);
            intent.putExtra("INFO_URL", clickedItem.getInfoUrl());
            startActivity(intent);
        });
    }
}
