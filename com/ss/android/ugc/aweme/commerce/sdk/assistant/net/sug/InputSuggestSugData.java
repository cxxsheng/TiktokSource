package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes52.dex */
public final class InputSuggestSugData {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("id")
    public final String id;

    public final String getContent() {
        return this.content;
    }

    public final String getId() {
        return this.id;
    }
}
