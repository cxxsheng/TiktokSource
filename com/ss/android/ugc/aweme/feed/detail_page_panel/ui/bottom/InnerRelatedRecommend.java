package com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class InnerRelatedRecommend implements Serializable {

    @SerializedName("daily_nums")
    public long dailyNums;

    @SerializedName("dismiss_seconds")
    public long dismissSeconds;

    @SerializedName("max_nums")
    public long maxNums;

    @SerializedName("show_after_seconds")
    public long showAfterSeconds;

    @SerializedName("text")
    public String text = "向上滑查看更多相关内容";

    @SerializedName("weekly_nums")
    public long weeklyNums;

    public final long getDailyNums() {
        return this.dailyNums;
    }

    public final long getDismissSeconds() {
        return this.dismissSeconds;
    }

    public final long getMaxNums() {
        return this.maxNums;
    }

    public final long getShowAfterSeconds() {
        return this.showAfterSeconds;
    }

    public final String getText() {
        return this.text;
    }

    public final long getWeeklyNums() {
        return this.weeklyNums;
    }

    public final void setDailyNums(long j) {
        this.dailyNums = j;
    }

    public final void setDismissSeconds(long j) {
        this.dismissSeconds = j;
    }

    public final void setMaxNums(long j) {
        this.maxNums = j;
    }

    public final void setShowAfterSeconds(long j) {
        this.showAfterSeconds = j;
    }

    public final void setWeeklyNums(long j) {
        this.weeklyNums = j;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }
}
