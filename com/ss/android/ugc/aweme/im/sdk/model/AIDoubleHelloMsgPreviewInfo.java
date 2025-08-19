package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class AIDoubleHelloMsgPreviewInfo implements Serializable {

    @SerializedName("richTextInfos")
    public List<RichTextInfo> richTextInfos;

    @SerializedName("text")
    public String text;

    public final List<RichTextInfo> getRichTextInfos() {
        return this.richTextInfos;
    }

    public final String getText() {
        return this.text;
    }

    public final void setRichTextInfos(List<RichTextInfo> list) {
        this.richTextInfos = list;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
