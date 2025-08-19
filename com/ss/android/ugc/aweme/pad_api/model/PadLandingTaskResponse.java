package com.ss.android.ugc.aweme.pad_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadLandingTaskResponse {

    @SerializedName("base_conf")
    public BaseConf baseConf;

    @SerializedName("failback")
    public FailBackConf failback;

    @SerializedName("landing_info")
    public PadLandingTask padLandingInfo;

    @SerializedName("status_code")
    public int status_code;

    @SerializedName("status_msg")
    public String status_msg;

    public final PadLandingTaskResponse copy(int i, String str, PadLandingTask padLandingTask, FailBackConf failBackConf, BaseConf baseConf) {
        return new PadLandingTaskResponse(i, str, padLandingTask, failBackConf, baseConf);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PadLandingTaskResponse)) {
            return false;
        }
        PadLandingTaskResponse padLandingTaskResponse = (PadLandingTaskResponse) obj;
        return this.status_code == padLandingTaskResponse.status_code && Intrinsics.areEqual(this.status_msg, padLandingTaskResponse.status_msg) && Intrinsics.areEqual(this.padLandingInfo, padLandingTaskResponse.padLandingInfo) && Intrinsics.areEqual(this.failback, padLandingTaskResponse.failback) && Intrinsics.areEqual(this.baseConf, padLandingTaskResponse.baseConf);
    }

    public int hashCode() {
        int i = this.status_code * 31;
        String str = this.status_msg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        PadLandingTask padLandingTask = this.padLandingInfo;
        int iHashCode2 = (iHashCode + (padLandingTask == null ? 0 : padLandingTask.hashCode())) * 31;
        FailBackConf failBackConf = this.failback;
        int iHashCode3 = (iHashCode2 + (failBackConf == null ? 0 : failBackConf.hashCode())) * 31;
        BaseConf baseConf = this.baseConf;
        return iHashCode3 + (baseConf != null ? baseConf.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadLandingTaskResponse(status_code=");
        sb.append(this.status_code);
        sb.append(", status_msg=");
        sb.append(this.status_msg);
        sb.append(", padLandingInfo=");
        sb.append(this.padLandingInfo);
        sb.append(", failback=");
        sb.append(this.failback);
        sb.append(", baseConf=");
        sb.append(this.baseConf);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseConf getBaseConf() {
        return this.baseConf;
    }

    public final FailBackConf getFailback() {
        return this.failback;
    }

    public final PadLandingTask getPadLandingInfo() {
        return this.padLandingInfo;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public PadLandingTaskResponse() {
        this(0, null, null, null, null);
    }

    public final void setBaseConf(BaseConf baseConf) {
        this.baseConf = baseConf;
    }

    public final void setFailback(FailBackConf failBackConf) {
        this.failback = failBackConf;
    }

    public final void setPadLandingInfo(PadLandingTask padLandingTask) {
        this.padLandingInfo = padLandingTask;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setStatus_msg(String str) {
        this.status_msg = str;
    }

    public PadLandingTaskResponse(int i, String str, PadLandingTask padLandingTask, FailBackConf failBackConf, BaseConf baseConf) {
        this.status_code = i;
        this.status_msg = str;
        this.padLandingInfo = padLandingTask;
        this.failback = failBackConf;
        this.baseConf = baseConf;
    }
}
