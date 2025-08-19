package com.ss.android.ugc.aweme.search.tabguide.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class DemotionInfo {

    @SerializedName("show_num")
    public final int LIZ;

    @SerializedName("no_click_show_num")
    public final int LIZIZ;

    @SerializedName("type")
    public final int LIZJ;

    @SerializedName("text")
    public final String LIZLLL;

    @SerializedName("icon_url")
    public final String LJ;

    @SerializedName("clickable")
    public final boolean LJFF;

    public final boolean getClickable() {
        return this.LJFF;
    }

    public final String getIconUrl() {
        return this.LJ;
    }

    public final int getNoClickShowNum() {
        return this.LIZIZ;
    }

    public final int getShowNum() {
        return this.LIZ;
    }

    public final String getText() {
        return this.LIZLLL;
    }

    public final int getType() {
        return this.LIZJ;
    }
}
