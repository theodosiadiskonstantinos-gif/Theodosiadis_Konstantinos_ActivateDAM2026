package com.example.sem4_tema;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "tiktoks")
public class TikTok implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String creatorName;
    private String category;
    private boolean isMonetized;
    private String targetAudience;
    private float rating;
    private boolean isPublic;

    public TikTok(String creatorName, String category, boolean isMonetized, String targetAudience, float rating, boolean isPublic) {
        this.creatorName = creatorName;
        this.category = category;
        this.isMonetized = isMonetized;
        this.targetAudience = targetAudience;
        this.rating = rating;
        this.isPublic = isPublic;
    }

    @Ignore
    protected TikTok(Parcel in) {
        id = in.readInt();
        creatorName = in.readString();
        category = in.readString();
        isMonetized = in.readByte() != 0;
        targetAudience = in.readString();
        rating = in.readFloat();
        isPublic = in.readByte() != 0;
    }

    public static final Creator<TikTok> CREATOR = new Creator<TikTok>() {
        @Override
        public TikTok createFromParcel(Parcel in) {
            return new TikTok(in);
        }

        @Override
        public TikTok[] newArray(int size) {
            return new TikTok[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(creatorName);
        dest.writeString(category);
        dest.writeByte((byte) (isMonetized ? 1 : 0));
        dest.writeString(targetAudience);
        dest.writeFloat(rating);
        dest.writeByte((byte) (isPublic ? 1 : 0));
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCreatorName() { return creatorName; }
    public void setCreatorName(String creatorName) { this.creatorName = creatorName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isMonetized() { return isMonetized; }
    public void setMonetized(boolean monetized) { isMonetized = monetized; }

    public String getTargetAudience() { return targetAudience; }
    public void setTargetAudience(String targetAudience) { this.targetAudience = targetAudience; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public boolean isPublic() { return isPublic; }
    public void setPublic(boolean aPublic) { isPublic = aPublic; }

    @Override
    public String toString() {
        return "TikTok Video:\n" +
                "• Creator: " + creatorName + "\n" +
                "• Category: " + category + "\n" +
                "• Monetized: " + (isMonetized ? "Yes" : "No") + "\n" +
                "• Audience: " + targetAudience + "\n" +
                "• Rating: " + rating + "★\n" +
                "• Public: " + (isPublic ? "Yes" : "No");
    }
}
