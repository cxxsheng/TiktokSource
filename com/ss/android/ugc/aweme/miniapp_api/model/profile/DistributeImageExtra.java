package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class DistributeImageExtra {

    @SerializedName("discount_info")
    public String discountInfo;

    @SerializedName("image_text")
    public String imageText;

    @SerializedName("use_introduction")
    public String useIntroduction;

    public final String getDiscountInfo() {
        return this.discountInfo;
    }

    public final String getImageText() {
        return this.imageText;
    }

    public final String getUseIntroduction() {
        return this.useIntroduction;
    }

    public final void setDiscountInfo(String str) {
        this.discountInfo = str;
    }

    public final void setImageText(String str) {
        this.imageText = str;
    }

    public final void setUseIntroduction(String str) {
        this.useIntroduction = str;
    }
}
