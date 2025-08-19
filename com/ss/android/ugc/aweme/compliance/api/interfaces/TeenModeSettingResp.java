package com.ss.android.ugc.aweme.compliance.api.interfaces;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes22.dex */
public final class TeenModeSettingResp extends BaseResponse {

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("pendant_settings")
    public final PendantSettings pendantSettings;

    @SerializedName("screen_time_settings")
    public final ScreenTimeData timeSettings;

    @SerializedName("use_local_time_zone")
    public final boolean useLocalTimeZone;

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final PendantSettings getPendantSettings() {
        return this.pendantSettings;
    }

    public final ScreenTimeData getTimeSettings() {
        return this.timeSettings;
    }

    public final boolean getUseLocalTimeZone() {
        return this.useLocalTimeZone;
    }
}
