package com.example.practice;

public class PracticeModel {
    int id;
    String name;
    double rating;
    String desc;
    PracticeModel() {}
    PracticeModel(int id, String name, double rating, String desc){
        this.id = id;
        this.name = name;
        this.rating = rating;
        this.desc = desc;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public int getId() {
        return id;
    }
}
