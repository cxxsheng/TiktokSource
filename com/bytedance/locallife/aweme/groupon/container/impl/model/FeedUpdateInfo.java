package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class FeedUpdateInfo {

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("data")
    public FeedUpdateItemStruct feedItemUpdateStruct;

    public final String getCardId() {
        return this.cardId;
    }

    public final FeedUpdateItemStruct getFeedItemUpdateStruct() {
        return this.feedItemUpdateStruct;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setFeedItemUpdateStruct(FeedUpdateItemStruct feedUpdateItemStruct) {
        this.feedItemUpdateStruct = feedUpdateItemStruct;
    }
}
