package com.ss.android.ugc.aweme.diversion.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoCutComplianceInfoResponse {

    @SerializedName("BaseResp")
    public final BaseResp baseResp;

    @SerializedName("ComplianceInfo")
    public final ComplianceInfo complianceInfo;

    public final VideoCutComplianceInfoResponse copy(BaseResp baseResp, ComplianceInfo complianceInfo) {
        return new VideoCutComplianceInfoResponse(baseResp, complianceInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoCutComplianceInfoResponse)) {
            return false;
        }
        VideoCutComplianceInfoResponse videoCutComplianceInfoResponse = (VideoCutComplianceInfoResponse) obj;
        return Intrinsics.areEqual(this.baseResp, videoCutComplianceInfoResponse.baseResp) && Intrinsics.areEqual(this.complianceInfo, videoCutComplianceInfoResponse.complianceInfo);
    }

    public int hashCode() {
        BaseResp baseResp = this.baseResp;
        int iHashCode = (baseResp == null ? 0 : baseResp.hashCode()) * 31;
        ComplianceInfo complianceInfo = this.complianceInfo;
        return iHashCode + (complianceInfo != null ? complianceInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCutComplianceInfoResponse(baseResp=");
        sb.append(this.baseResp);
        sb.append(", complianceInfo=");
        sb.append(this.complianceInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseResp getBaseResp() {
        return this.baseResp;
    }

    public final ComplianceInfo getComplianceInfo() {
        return this.complianceInfo;
    }

    public VideoCutComplianceInfoResponse() {
        this(null, null);
    }

    public VideoCutComplianceInfoResponse(BaseResp baseResp, ComplianceInfo complianceInfo) {
        this.baseResp = baseResp;
        this.complianceInfo = complianceInfo;
    }
}
