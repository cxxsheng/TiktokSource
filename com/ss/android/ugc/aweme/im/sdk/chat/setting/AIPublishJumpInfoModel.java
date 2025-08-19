package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AIPublishJumpInfoModel implements Serializable {

    @SerializedName("jump_text")
    public String jumpText = "";

    @SerializedName("jump_link")
    public String jumpLink = "";

    public final String getJumpLink() {
        return this.jumpLink;
    }

    public final String getJumpText() {
        return this.jumpText;
    }

    public final void setJumpLink(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpLink = str;
    }

    public final void setJumpText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpText = str;
    }
}
