package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model;

import X.C1EEU;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes46.dex */
public final class CommonCard implements Serializable {
    public static final C1EEU Companion = new Object() { // from class: X.1EEU
    };

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("category_id")
    public final Integer categoryId;

    @SerializedName("product_info")
    public final Promotion productCardInfo;
    public String requestId;

    @SerializedName("trend_info")
    public final TrendCardWrapper trendCardInfo;

    @SerializedName("video_info")
    public final AwemeWrapper videoCardInfo;

    public final Integer getCardType() {
        return this.cardType;
    }

    public final Integer getCategoryId() {
        return this.categoryId;
    }

    public final Promotion getProductCardInfo() {
        return this.productCardInfo;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final TrendCardWrapper getTrendCardInfo() {
        return this.trendCardInfo;
    }

    public final AwemeWrapper getVideoCardInfo() {
        return this.videoCardInfo;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }
}
