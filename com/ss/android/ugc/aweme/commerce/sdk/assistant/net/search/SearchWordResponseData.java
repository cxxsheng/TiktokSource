package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes13.dex */
public final class SearchWordResponseData {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final String getContent() {
        return this.content;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }
}
