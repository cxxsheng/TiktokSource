package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class RemoteCityStyleConfig {

    @SerializedName("bg_end_color")
    public String bgEndColor;

    @SerializedName("bg_start_color")
    public String bgStartColor;

    @SerializedName("bottom_margin_dp")
    public int bottomMarginDp;

    public final String getBgEndColor() {
        return this.bgEndColor;
    }

    public final String getBgStartColor() {
        return this.bgStartColor;
    }

    public final int getBottomMarginDp() {
        return this.bottomMarginDp;
    }
}
