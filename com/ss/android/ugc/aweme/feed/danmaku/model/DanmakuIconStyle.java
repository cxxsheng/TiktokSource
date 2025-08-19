package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class DanmakuIconStyle {

    @SerializedName("icon_url")
    public String icon;

    @SerializedName("icon_index")
    public int iconIndex;

    @SerializedName("source")
    public int source;

    public static /* synthetic */ void getSource$annotations() {
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getIconIndex() {
        return this.iconIndex;
    }

    public final int getSource() {
        return this.source;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setIconIndex(int i) {
        this.iconIndex = i;
    }

    public final void setSource(int i) {
        this.source = i;
    }
}
