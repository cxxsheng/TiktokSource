package com.ss.android.ugc.aweme.slide.api;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class WalletSubData {

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName("sub_title_extra")
    public final String subTitleExtra;

    @SerializedName("sub_title_type")
    public final String subTitleType;

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getSubTitleExtra() {
        return this.subTitleExtra;
    }

    public final String getSubTitleType() {
        return this.subTitleType;
    }
}
