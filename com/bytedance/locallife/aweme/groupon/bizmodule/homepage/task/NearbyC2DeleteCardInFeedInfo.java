package com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public final class NearbyC2DeleteCardInFeedInfo {

    @SerializedName("delete_card_id")
    public final String deleteCardId;

    public final String getDeleteCardId() {
        return this.deleteCardId;
    }

    public NearbyC2DeleteCardInFeedInfo() {
        this(null);
    }

    public NearbyC2DeleteCardInFeedInfo(String str) {
        this.deleteCardId = str;
    }
}
