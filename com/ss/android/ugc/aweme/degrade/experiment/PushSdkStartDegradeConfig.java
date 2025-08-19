package com.ss.android.ugc.aweme.degrade.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class PushSdkStartDegradeConfig {

    @SerializedName("bootfinish_delay_time")
    public long delayTime;

    @SerializedName("enable")
    public boolean enable;

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setDelayTime(long j) {
        this.delayTime = j;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
