package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentMentionInfo implements Serializable {

    @SerializedName("range")
    public Range range;

    @SerializedName("text")
    public String text;

    @SerializedName("uid")
    public String uid;

    public final Range getRange() {
        return this.range;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void setRange(Range range) {
        this.range = range;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
