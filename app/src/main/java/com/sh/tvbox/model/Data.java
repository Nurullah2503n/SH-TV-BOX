package com.sh.tvbox.model;

public class Data {
    public String id;
    public String title;
    public String streamUrl;
    public String posterUrl;
    public String category;

    public Data(String id, String title, String streamUrl, String posterUrl, String category) {
        this.id = id;
        this.title = title;
        this.streamUrl = streamUrl;
        this.posterUrl = posterUrl;
        this.category = category;
    }
}
