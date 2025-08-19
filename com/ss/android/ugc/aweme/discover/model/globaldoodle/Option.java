package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class Option implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("id")
    public final String id;

    @SerializedName("key")
    public final String key;

    public final String getContent() {
        return this.content;
    }

    public final String getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }
}
