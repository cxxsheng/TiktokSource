package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VCAudioResult {

    @SerializedName("reserved_info")
    public final VCReservedInfo reservedInfo;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_text")
    public final String statusText;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("url")
    public final String url;

    public final VCAudioResult copy(String str, int i, String str2, String str3, VCReservedInfo vCReservedInfo) {
        return new VCAudioResult(str, i, str2, str3, vCReservedInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VCAudioResult)) {
            return false;
        }
        VCAudioResult vCAudioResult = (VCAudioResult) obj;
        return Intrinsics.areEqual(this.url, vCAudioResult.url) && this.statusCode == vCAudioResult.statusCode && Intrinsics.areEqual(this.statusText, vCAudioResult.statusText) && Intrinsics.areEqual(this.taskId, vCAudioResult.taskId) && Intrinsics.areEqual(this.reservedInfo, vCAudioResult.reservedInfo);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.statusCode) * 31;
        String str2 = this.statusText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taskId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VCReservedInfo vCReservedInfo = this.reservedInfo;
        return iHashCode3 + (vCReservedInfo != null ? vCReservedInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VCAudioResult(url=");
        sb.append(this.url);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusText=");
        sb.append(this.statusText);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", reservedInfo=");
        sb.append(this.reservedInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VCReservedInfo getReservedInfo() {
        return this.reservedInfo;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getUrl() {
        return this.url;
    }

    public VCAudioResult() {
        this("", 0, "", "", new VCReservedInfo(""));
    }

    public VCAudioResult(String str, int i, String str2, String str3, VCReservedInfo vCReservedInfo) {
        this.url = str;
        this.statusCode = i;
        this.statusText = str2;
        this.taskId = str3;
        this.reservedInfo = vCReservedInfo;
    }
}
