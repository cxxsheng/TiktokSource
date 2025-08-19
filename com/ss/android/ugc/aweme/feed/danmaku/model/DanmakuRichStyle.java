package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class DanmakuRichStyle {

    @SerializedName("icon_style")
    public DanmakuIconStyle iconStyle;

    @SerializedName("source")
    public int source;

    @SerializedName("text_style")
    public DanmakuTextStyle textStyle;

    public static /* synthetic */ void getSource$annotations() {
    }

    public final DanmakuIconStyle getIconStyle() {
        return this.iconStyle;
    }

    public final int getSource() {
        return this.source;
    }

    public final DanmakuTextStyle getTextStyle() {
        return this.textStyle;
    }

    public final void setIconStyle(DanmakuIconStyle danmakuIconStyle) {
        this.iconStyle = danmakuIconStyle;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setTextStyle(DanmakuTextStyle danmakuTextStyle) {
        this.textStyle = danmakuTextStyle;
    }
}
