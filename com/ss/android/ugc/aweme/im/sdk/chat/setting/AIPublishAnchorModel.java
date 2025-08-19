package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AIPublishAnchorModel implements Serializable {

    @SerializedName("anchor_type")
    public int anchorType;

    @SerializedName("anchor_id")
    public String anchorId = "";

    @SerializedName("anchor_title")
    public String anchorTitle = "";

    @SerializedName("anchor_tag")
    public String anchorTag = "";

    @SerializedName("anchor_icon")
    public String anchorIcon = "";

    public final String getAnchorIcon() {
        return this.anchorIcon;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAnchorTag() {
        return this.anchorTag;
    }

    public final String getAnchorTitle() {
        return this.anchorTitle;
    }

    public final int getAnchorType() {
        return this.anchorType;
    }

    public final void setAnchorType(int i) {
        this.anchorType = i;
    }

    public final void setAnchorIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorIcon = str;
    }

    public final void setAnchorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorId = str;
    }

    public final void setAnchorTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorTag = str;
    }

    public final void setAnchorTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorTitle = str;
    }
}
