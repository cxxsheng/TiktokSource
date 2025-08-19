package com.ss.android.ugc.aweme.feed.model.longvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes45.dex */
public final class RevisitGuide {

    @SerializedName("guide_cover")
    public final UrlModel guideCover;

    @SerializedName("guide_cover_text")
    public final GuideCoverText guideCoverText;

    @SerializedName("max_show_num")
    public final int maxShowNum;

    @SerializedName("need_guide")
    public final boolean needGuide;

    @SerializedName("show_interval_duration")
    public final int showIntervalDuration;

    @SerializedName("show_start_time")
    public final int showStartTime;

    public final UrlModel LIZ() {
        return this.guideCover;
    }

    public final GuideCoverText LIZIZ() {
        return this.guideCoverText;
    }

    public final int LIZJ() {
        return this.maxShowNum;
    }

    public final boolean LIZLLL() {
        return this.needGuide;
    }

    public final int LJ() {
        return this.showIntervalDuration;
    }

    public final int LJFF() {
        return this.showStartTime;
    }
}
