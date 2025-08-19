package com.ss.android.ugc.aweme.teen.protection.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.api.interfaces.ScreenTimeData;

/* loaded from: classes22.dex */
public final class RecordResponse extends BaseResponse {

    @SerializedName("server_timestamp")
    public long serverTimeStamp;

    @SerializedName("screen_time_settings")
    public final ScreenTimeData timeSettings;

    @SerializedName("total_duration")
    public long totalDuration;

    public final long getServerTimeStamp() {
        return this.serverTimeStamp;
    }

    public final ScreenTimeData getTimeSettings() {
        return this.timeSettings;
    }

    public final long getTotalDuration() {
        return this.totalDuration;
    }

    public final void setServerTimeStamp(long j) {
        this.serverTimeStamp = j;
    }

    public final void setTotalDuration(long j) {
        this.totalDuration = j;
    }
}
