package com.ss.android.ugc.aweme.miniapp_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes43.dex */
public class CityModel {

    @SerializedName("children")
    public List<CityModel> children;

    @SerializedName("id")
    public int id;

    @SerializedName("level")
    public int level;

    @SerializedName("name")
    public String name;

    @SerializedName("parent")
    public int parent;

    public List<CityModel> getChildren() {
        return this.children;
    }

    public int getId() {
        return this.id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public int getParent() {
        return this.parent;
    }

    public void setChildren(List<CityModel> list) {
        this.children = list;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParent(int i) {
        this.parent = i;
    }
}
