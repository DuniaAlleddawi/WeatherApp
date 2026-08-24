package com.example.finalproject.Domains;

public class Hourly {
    private String hour;
    private int tmp;
    private  String picPath;

    public Hourly(String hour, int tmp,String picPath) {
        this.hour = hour;
        this.tmp = tmp;
        this.picPath = picPath;
    }
    public String getHour() {
        return hour;
    }

    public void setHour(String hour) {
        this.hour = hour;
    }

    public int getTmp() {
        return tmp;
    }

    public void setTmp(int tmp) {
        this.tmp = tmp;
    }

    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }
}
