package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes45.dex */
public final class EntTheaterSkinConfig {

    @SerializedName("background_color")
    public String bgColor;

    @SerializedName("link")
    public String schema;

    @SerializedName("cover")
    public UrlModel topBgImg;

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final UrlModel getTopBgImg() {
        return this.topBgImg;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTopBgImg(UrlModel urlModel) {
        this.topBgImg = urlModel;
    }
}
