package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes17.dex */
public final class FeedUpdateItemStruct {

    @SerializedName("aweme_info")
    public Aweme awemeInfo;

    @SerializedName("dynamic_info")
    public NearbyC2DynamicCard dynamicInfo;

    public final Aweme getAwemeInfo() {
        return this.awemeInfo;
    }

    public final NearbyC2DynamicCard getDynamicInfo() {
        return this.dynamicInfo;
    }

    public final void setAwemeInfo(Aweme aweme) {
        this.awemeInfo = aweme;
    }

    public final void setDynamicInfo(NearbyC2DynamicCard nearbyC2DynamicCard) {
        this.dynamicInfo = nearbyC2DynamicCard;
    }
}
