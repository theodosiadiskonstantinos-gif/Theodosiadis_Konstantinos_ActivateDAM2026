package com.example.sem4_tema;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {TikTok.class}, version = 1)
public abstract class TikTokDatabase extends RoomDatabase {

    private static TikTokDatabase instance;

    public abstract TikTokDao tikTokDao();

    public static synchronized TikTokDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            TikTokDatabase.class,
                            "tiktok_database"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
