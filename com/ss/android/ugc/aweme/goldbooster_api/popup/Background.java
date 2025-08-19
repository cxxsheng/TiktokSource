package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class Background {

    @SerializedName("color")
    public final String color;

    @SerializedName("radius")
    public final int radius;

    public final String getColor() {
        return this.color;
    }

    public final int getRadius() {
        return this.radius;
    }

    public Background() {
        this(null, 0);
    }

    public Background(String str, int i) {
        this.color = str;
        this.radius = i;
    }
}
