package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes47.dex */
public final class TipSug {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("sug_id")
    public final String sugId;

    public final String getContent() {
        return this.content;
    }

    public final String getSugId() {
        return this.sugId;
    }
}
