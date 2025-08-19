package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class ImageWidget extends BaseWidget {

    @SerializedName("enlarge")
    public final boolean enlarge;

    @SerializedName("height")
    public final int height;

    @SerializedName("image_url")
    public final String imageUrl;

    @SerializedName("width")
    public final int width;

    public final boolean getEnlarge() {
        return this.enlarge;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getWidth() {
        return this.width;
    }

    public ImageWidget(int i, int i2, String str, boolean z) {
        super(null);
        this.width = i;
        this.height = i2;
        this.imageUrl = str;
        this.enlarge = z;
    }
}
