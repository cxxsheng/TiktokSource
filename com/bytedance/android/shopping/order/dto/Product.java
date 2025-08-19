package com.bytedance.android.shopping.order.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class Product implements Serializable {

    @SerializedName("img")
    public final String img;

    @SerializedName("name")
    public final String name;

    public final String getImg() {
        return this.img;
    }

    public final String getName() {
        return this.name;
    }

    public Product() {
        this("", "");
    }

    public Product(String str, String str2) {
        this.name = str;
        this.img = str2;
    }
}
