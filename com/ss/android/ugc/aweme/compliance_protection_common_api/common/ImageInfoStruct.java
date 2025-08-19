package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class ImageInfoStruct implements Serializable {

    @SerializedName("is_gif")
    public final boolean isGif;

    @SerializedName("url")
    public final String imageUrl = "";

    @SerializedName("width")
    public final int width = 1;

    @SerializedName("height")
    public final int height = 1;

    public final int getHeight() {
        return this.height;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isGif() {
        return this.isGif;
    }
}
