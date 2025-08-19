package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class GuessLikeAdData {

    @SerializedName("has_ad_tag")
    public Boolean hasAdTag = Boolean.FALSE;

    @SerializedName("is_ad")
    public boolean isAd;

    @SerializedName("raw_ad_data")
    public String rawAdData;

    public final Boolean getHasAdTag() {
        return this.hasAdTag;
    }

    public final String getRawAdData() {
        return this.rawAdData;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final void setAd(boolean z) {
        this.isAd = z;
    }

    public final void setHasAdTag(Boolean bool) {
        this.hasAdTag = bool;
    }

    public final void setRawAdData(String str) {
        this.rawAdData = str;
    }
}
