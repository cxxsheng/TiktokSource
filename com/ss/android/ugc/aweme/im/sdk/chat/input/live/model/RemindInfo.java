package com.ss.android.ugc.aweme.im.sdk.chat.input.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class RemindInfo implements Serializable {

    @SerializedName("status")
    public final Integer status = 0;

    @SerializedName("text")
    public final String text;

    public final Integer getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }
}
