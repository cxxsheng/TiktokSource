package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VoipCallConfigResponse {

    @SerializedName("call_info")
    public final Call callInfo;

    @SerializedName("err_no")
    public final int errNO;

    @SerializedName("err_tips")
    public final String errTips;

    @SerializedName("external_individual")
    public final Individual externalIndividual;

    @SerializedName("individual")
    public final Individual individual;

    @SerializedName("message")
    public final int message;
    public long requestTime;

    public final VoipCallConfigResponse copy(int i, int i2, String str, Call call, Individual individual, Individual individual2, long j) {
        return new VoipCallConfigResponse(i, i2, str, call, individual, individual2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoipCallConfigResponse)) {
            return false;
        }
        VoipCallConfigResponse voipCallConfigResponse = (VoipCallConfigResponse) obj;
        return this.errNO == voipCallConfigResponse.errNO && this.message == voipCallConfigResponse.message && Intrinsics.areEqual(this.errTips, voipCallConfigResponse.errTips) && Intrinsics.areEqual(this.callInfo, voipCallConfigResponse.callInfo) && Intrinsics.areEqual(this.individual, voipCallConfigResponse.individual) && Intrinsics.areEqual(this.externalIndividual, voipCallConfigResponse.externalIndividual) && this.requestTime == voipCallConfigResponse.requestTime;
    }

    public int hashCode() {
        int i = ((this.errNO * 31) + this.message) * 31;
        String str = this.errTips;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Call call = this.callInfo;
        int iHashCode2 = (iHashCode + (call == null ? 0 : call.hashCode())) * 31;
        Individual individual = this.individual;
        int iHashCode3 = (iHashCode2 + (individual == null ? 0 : individual.hashCode())) * 31;
        Individual individual2 = this.externalIndividual;
        int iHashCode4 = (iHashCode3 + (individual2 != null ? individual2.hashCode() : 0)) * 31;
        long j = this.requestTime;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipCallConfigResponse(errNO=");
        sb.append(this.errNO);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", errTips=");
        sb.append(this.errTips);
        sb.append(", callInfo=");
        sb.append(this.callInfo);
        sb.append(", individual=");
        sb.append(this.individual);
        sb.append(", externalIndividual=");
        sb.append(this.externalIndividual);
        sb.append(", requestTime=");
        sb.append(this.requestTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Call getCallInfo() {
        return this.callInfo;
    }

    public final int getErrNO() {
        return this.errNO;
    }

    public final String getErrTips() {
        return this.errTips;
    }

    public final Individual getExternalIndividual() {
        return this.externalIndividual;
    }

    public final Individual getIndividual() {
        return this.individual;
    }

    public final int getMessage() {
        return this.message;
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final void setRequestTime(long j) {
        this.requestTime = j;
    }

    public VoipCallConfigResponse(int i, int i2, String str, Call call, Individual individual, Individual individual2, long j) {
        this.errNO = i;
        this.message = i2;
        this.errTips = str;
        this.callInfo = call;
        this.individual = individual;
        this.externalIndividual = individual2;
        this.requestTime = j;
    }
}
