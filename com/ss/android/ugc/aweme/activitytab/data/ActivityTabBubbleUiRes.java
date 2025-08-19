package com.ss.android.ugc.aweme.activitytab.data;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ActivityTabBubbleUiRes extends TimeRes {

    @SerializedName("court_id")
    public String cid = "";

    @SerializedName("bubble_text")
    public String bubbleText = "";

    public final String getBubbleText() {
        return this.bubbleText;
    }

    public final String getCid() {
        return this.cid;
    }

    public final void setBubbleText(String str) {
        this.bubbleText = str;
    }

    public final void setCid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cid = str;
    }
}
