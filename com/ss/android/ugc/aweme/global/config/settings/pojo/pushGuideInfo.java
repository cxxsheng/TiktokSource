package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class pushGuideInfo {

    @SerializedName("close_count_limit")
    public Integer closeCountLimit = 3;

    @SerializedName("showup_interval")
    public Integer showupInterval = 15;

    public Integer getCloseCountLimit() {
        return this.closeCountLimit;
    }

    public Integer getShowupInterval() {
        return this.showupInterval;
    }
}
