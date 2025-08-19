package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes6.dex */
public final class MergeMsgPrepareRes extends BaseResponse {

    @SerializedName("send_id")
    public final String sendId;

    @SerializedName("verified_content")
    public String verifiedContent;

    public final String getSendId() {
        return this.sendId;
    }

    public final String getVerifiedContent() {
        return this.verifiedContent;
    }

    public final void setVerifiedContent(String str) {
        this.verifiedContent = str;
    }
}
