package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class FormatAdaptConfig implements Serializable {

    @SerializedName("force_change_chattype")
    public final int forceChangeChatType = 1;

    public final int getForceChangeChatType() {
        return this.forceChangeChatType;
    }
}
