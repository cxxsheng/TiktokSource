package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiSearchImageBackgroundConfig implements Serializable {

    @SerializedName("fixed_height")
    public Integer fixedHeight;

    @SerializedName("image_url")
    public String imageUrl;

    public final Integer getFixedHeight() {
        return this.fixedHeight;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final void setFixedHeight(Integer num) {
        this.fixedHeight = num;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }
}
