package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogItemThinkContent extends PlogStreamContent {

    @SerializedName("mode")
    public int mode;

    @SerializedName("text")
    public String text;

    public final int getMode() {
        return this.mode;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public String getStreamString() {
        return this.text;
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public String getTextOnly() {
        String str = this.text;
        if (str == null) {
            return "";
        }
        return str;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.text;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + this.mode;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public void setStreamString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.text = value;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
    public PlogStreamContent cloneByText(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        PlogItemThinkContent plogItemThinkContent = new PlogItemThinkContent();
        plogItemThinkContent.text = str;
        plogItemThinkContent.mode = this.mode;
        return plogItemThinkContent;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlogItemThinkContent)) {
            return false;
        }
        PlogItemThinkContent plogItemThinkContent = (PlogItemThinkContent) obj;
        if (Intrinsics.areEqual(this.text, plogItemThinkContent.text) && this.mode == plogItemThinkContent.mode) {
            return true;
        }
        return false;
    }
}
