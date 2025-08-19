package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class Icon {

    @SerializedName("padding")
    public final int padding;

    @SerializedName("radius")
    public final int radius;

    @SerializedName("size")
    public final int size;

    @SerializedName("url")
    public final String url;

    public final int getPadding() {
        return this.padding;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public Icon() {
        this(null, 0, 0, 0);
    }

    public Icon(String str, int i, int i2, int i3) {
        this.url = str;
        this.size = i;
        this.radius = i2;
        this.padding = i3;
    }
}
