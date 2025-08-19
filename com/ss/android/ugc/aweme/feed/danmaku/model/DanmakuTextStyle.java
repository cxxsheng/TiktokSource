package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class DanmakuTextStyle {

    @SerializedName("length")
    public int length;

    @SerializedName("start")
    public int start;

    @SerializedName("underline")
    public boolean underline;

    public final int getLength() {
        return this.length;
    }

    public final int getStart() {
        return this.start;
    }

    public final boolean getUnderline() {
        return this.underline;
    }

    public final void setLength(int i) {
        this.length = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public final void setUnderline(boolean z) {
        this.underline = z;
    }
}
