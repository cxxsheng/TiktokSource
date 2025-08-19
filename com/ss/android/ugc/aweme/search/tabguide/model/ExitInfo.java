package com.ss.android.ugc.aweme.search.tabguide.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ExitInfo implements Serializable {
    public transient boolean a;

    @SerializedName("bubble_show_gap_second")
    public final int bubbleShowGapSecond = 600;

    @SerializedName("daily_click_show_num")
    public final int dailyClickShowNum;

    @SerializedName("daily_tab_type_max_show_num")
    public final int dailyTabTypeMaxShowNum;

    @SerializedName("daily_total_type_max_show_num")
    public final int dailyTotalTypeMaxShowNum;

    @SerializedName("click_num")
    public final int exitClickNum;

    @SerializedName("show_num")
    public final int exitShowNum;

    @SerializedName("no_click_show_num")
    public final int noClickShowNum;

    @SerializedName("no_click_show_second")
    public final int noClickShowSecond;

    @SerializedName("once_max_tab_num")
    public final int onceMaxTabNum;

    @SerializedName("show_second")
    public final Integer showSecond;

    @SerializedName("single_click_not_show_second")
    public final int singleClickNotShowSecond;

    public final int getBubbleShowGapSecond() {
        return this.bubbleShowGapSecond;
    }

    public final int getDailyClickShowNum() {
        return this.dailyClickShowNum;
    }

    public final int getDailyTabTypeMaxShowNum() {
        return this.dailyTabTypeMaxShowNum;
    }

    public final int getDailyTotalTypeMaxShowNum() {
        return this.dailyTotalTypeMaxShowNum;
    }

    public final int getExitClickNum() {
        return this.exitClickNum;
    }

    public final int getExitShowNum() {
        return this.exitShowNum;
    }

    public final int getNoClickShowNum() {
        return this.noClickShowNum;
    }

    public final int getNoClickShowSecond() {
        return this.noClickShowSecond;
    }

    public final int getOnceMaxTabNum() {
        return this.onceMaxTabNum;
    }

    public final Integer getShowSecond() {
        return this.showSecond;
    }

    public final int getSingleClickNotShowSecond() {
        return this.singleClickNotShowSecond;
    }

    public final boolean isGlobal() {
        return this.a;
    }

    public final void setGlobal(boolean z) {
        this.a = z;
    }
}
