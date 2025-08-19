package com.bytedance.sdk.adinnovation.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public class ComponentData implements Serializable {

    @SerializedName("data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String data;

    @SerializedName("url")
    public String url;

    public String getData() {
        return this.data;
    }

    public String getUrl() {
        return this.url;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
