package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class AdDataParams {

    @SerializedName(alternate = {"ad_id"}, value = "aid")
    public long aid;

    @SerializedName(alternate = {"creative_id"}, value = "cid")
    public long cid;

    @SerializedName("live_sdk_info_extra")
    public final String liveSDKInfoExtra;

    @SerializedName("log_extra")
    public String log_extra;

    public final long getAid() {
        return this.aid;
    }

    public final long getCid() {
        return this.cid;
    }

    public final String getLiveSDKInfoExtra() {
        return this.liveSDKInfoExtra;
    }

    public final String getLog_extra() {
        return this.log_extra;
    }

    public final void setAid(long j) {
        this.aid = j;
    }

    public final void setCid(long j) {
        this.cid = j;
    }

    public final void setLog_extra(String str) {
        this.log_extra = str;
    }

    public AdDataParams(long j, long j2, String str, String str2) {
        this.aid = j;
        this.cid = j2;
        this.log_extra = str;
        this.liveSDKInfoExtra = str2;
    }
}
