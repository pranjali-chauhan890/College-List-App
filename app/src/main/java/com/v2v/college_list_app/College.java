package com.v2v.college_list_app;

public class College {
    private String name;
    private String location;

    public College(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }
}
