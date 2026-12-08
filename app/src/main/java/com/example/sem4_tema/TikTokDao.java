package com.example.sem4_tema;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface TikTokDao {

    @Insert
    void insert(TikTok video);

    @Query("SELECT * FROM tiktoks")
    List<TikTok> getAll();

    @Query("SELECT * FROM tiktoks WHERE creatorName = :name LIMIT 1")
    TikTok getByCreator(String name);

    @Update
    void update(TikTok video);

    @Delete
    void delete(TikTok video);

    @Query("DELETE FROM tiktoks WHERE rating < :minRating")
    void deleteLowRating(float minRating);
}
