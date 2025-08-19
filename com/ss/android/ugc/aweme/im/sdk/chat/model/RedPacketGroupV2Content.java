package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class RedPacketGroupV2Content extends BaseRedPacketContent {

    @SerializedName("ref_title")
    public String refTitle;

    public final String getRefTitle() {
        return this.refTitle;
    }

    public final void setRefTitle(String str) {
        this.refTitle = str;
    }
}
