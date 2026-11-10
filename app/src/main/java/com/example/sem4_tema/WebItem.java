package com.example.sem4_tema;

public class WebItem {
    private String description;
    private String imageUrl;
    private String infoUrl;

    public WebItem(String description, String imageUrl, String infoUrl) {
        this.description = description;
        this.imageUrl = imageUrl;
        this.infoUrl = infoUrl;
    }
    public String getDescription() {return  description;}
    public String getImageUrl() {return imageUrl;}
    public String getInfoUrl() {return infoUrl;}
}
