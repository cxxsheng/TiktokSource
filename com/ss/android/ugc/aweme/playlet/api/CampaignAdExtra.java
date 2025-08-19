package com.ss.android.ugc.aweme.playlet.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* loaded from: classes28.dex */
public final class CampaignAdExtra {

    @SerializedName("ad_id")
    public long adId;

    @SerializedName("from_hot_group_id")
    public String fromHotGroupId;

    @SerializedName("is_ad")
    public int isAd;

    @SerializedName("is_soft_ad")
    public int isSoftAd;

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }
}
