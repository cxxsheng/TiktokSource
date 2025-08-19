package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public final class DelayCloseInfo {

    @SerializedName("delay_time")
    public final Long delayTime;

    @SerializedName("is_auto_close")
    public final Boolean isAutoClose;

    public final Long getDelayTime() {
        return this.delayTime;
    }

    public final Boolean isAutoClose() {
        return this.isAutoClose;
    }

    public DelayCloseInfo() {
        this(Boolean.FALSE, 0L);
    }

    public DelayCloseInfo(Boolean bool, Long l) {
        this.isAutoClose = bool;
        this.delayTime = l;
    }
}
