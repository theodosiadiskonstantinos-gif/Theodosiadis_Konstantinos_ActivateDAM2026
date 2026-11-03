package com.example.sem4_tema;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class TikTokAdapter extends ArrayAdapter<TikTok> {
    public TikTokAdapter(Context context, ArrayList<TikTok> tiktokList) {
        super(context,0,tiktokList);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_tiktok,parent,false);
        }
        TikTok currentItem = getItem(position);

        TextView tvRowName = convertView.findViewById(R.id.tvRowName);
        TextView tvRowCategory = convertView.findViewById(R.id.tvRowCategory);
        TextView tvRowRating = convertView.findViewById(R.id.tvRowRating);

        if(currentItem != null){
            tvRowName.setText(" Creator: "+ currentItem.getCreatorName());
            tvRowCategory.setText(" Category: "+ currentItem.getCategory());
            tvRowRating.setText(" Rating: "+ currentItem.getRating());
        }
        return convertView;
    }
}
