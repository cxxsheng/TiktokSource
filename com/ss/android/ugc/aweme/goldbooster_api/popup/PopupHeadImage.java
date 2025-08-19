package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class PopupHeadImage {

    @SerializedName("height")
    public final int height;

    @SerializedName("position")
    public final int position;

    @SerializedName("url")
    public final String url;

    public final int getHeight() {
        return this.height;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getUrl() {
        return this.url;
    }

    public PopupHeadImage() {
        this(0, 0, null);
    }

    public PopupHeadImage(int i, int i2, String str) {
        this.height = i;
        this.position = i2;
        this.url = str;
    }
}
