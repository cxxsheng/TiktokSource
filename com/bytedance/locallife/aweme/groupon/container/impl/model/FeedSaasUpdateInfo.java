package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class FeedSaasUpdateInfo {

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("card_rawdata")
    public String feedSaasItemUpdateStruct;

    public final String getCardId() {
        return this.cardId;
    }

    public final String getFeedSaasItemUpdateStruct() {
        return this.feedSaasItemUpdateStruct;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setFeedSaasItemUpdateStruct(String str) {
        this.feedSaasItemUpdateStruct = str;
    }
}
