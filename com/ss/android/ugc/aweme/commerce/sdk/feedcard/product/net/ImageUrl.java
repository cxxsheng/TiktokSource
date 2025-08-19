package com.ss.android.ugc.aweme.commerce.sdk.feedcard.product.net;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class ImageUrl {

    @SerializedName("height")
    public final int height;

    @SerializedName("url_list")
    public final List<String> urlList;

    @SerializedName("width")
    public final int width;

    public final int getHeight() {
        return this.height;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }
}
