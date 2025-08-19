package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class RedPacketFaceToFaceContent extends BaseRedPacketContent {

    @SerializedName("bottom_title")
    public String bottomTitle;

    public final String getBottomTitle() {
        return this.bottomTitle;
    }

    public final void setBottomTitle(String str) {
        this.bottomTitle = str;
    }
}
