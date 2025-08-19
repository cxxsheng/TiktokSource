package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class CreateGroupSayHelloConfig {

    @SerializedName("type")
    public final String type;

    @SerializedName("start_time")
    public final long startTime = -1;

    @SerializedName("end_time")
    public final long endTime = -1;

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getType() {
        return this.type;
    }
}
