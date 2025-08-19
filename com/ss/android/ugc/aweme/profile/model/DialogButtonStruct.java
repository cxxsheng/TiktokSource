package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes33.dex */
public class DialogButtonStruct {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("goto_url")
    public String gotoUrl;

    public final String LIZ() {
        return this.content;
    }

    public final String LIZIZ() {
        return this.gotoUrl;
    }
}
