package com.example.ac_digimonapi_13_11_2025.models;

import java.io.Serializable;

public class Digimon implements Serializable {
    private String name;
    private String img;
    private String level;

    public String getName() {
        return name;
    }

    public String getImg() {
        return img;
    }

    public String getLevel() {
        return level;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
