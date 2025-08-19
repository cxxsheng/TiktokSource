package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class XrRTMAckInfo {

    @SerializedName("from_uid")
    public String from_uid;

    @SerializedName("identifier")
    public String identifier;

    @SerializedName("ts")
    public Long ts;

    public final String getFrom_uid() {
        return this.from_uid;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final Long getTs() {
        return this.ts;
    }

    public XrRTMAckInfo() {
        this("", "", 0L);
    }

    public final void setFrom_uid(String str) {
        this.from_uid = str;
    }

    public final void setIdentifier(String str) {
        this.identifier = str;
    }

    public final void setTs(Long l) {
        this.ts = l;
    }

    public XrRTMAckInfo(String str, String str2, Long l) {
        this.identifier = str;
        this.from_uid = str2;
        this.ts = l;
    }
}
