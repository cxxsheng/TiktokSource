package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes18.dex */
public final class DiggItemResponse extends BaseResponse implements FeedBlockInteractionInfoGetter {

    @SerializedName("popup")
    public final FeedBlockInteractionPopupInfo blockInteractionPopupInfo;

    @SerializedName("second_verify_type")
    public String secondVerifyType;

    public final FeedBlockInteractionPopupInfo getBlockInteractionPopupInfo() {
        return this.blockInteractionPopupInfo;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionInfoGetter
    public FeedBlockInteractionPopupInfo getPopupInfo() {
        return this.blockInteractionPopupInfo;
    }

    public final String getSecondVerifyType() {
        return this.secondVerifyType;
    }

    public final void setSecondVerifyType(String str) {
        this.secondVerifyType = str;
    }
}
