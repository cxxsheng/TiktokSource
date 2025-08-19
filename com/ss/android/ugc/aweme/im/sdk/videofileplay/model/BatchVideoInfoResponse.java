package com.ss.android.ugc.aweme.im.sdk.videofileplay.model;

import X.C1752000vaF;
import X.C963470b4Q;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BatchVideoInfoResponse {

    @SerializedName("data")
    public final C963470b4Q batchVideoInfo;

    @SerializedName("err_no")
    public final Integer errorNum;

    @SerializedName("err_tips")
    public final String errorTips;

    public final BatchVideoInfoResponse copy(Integer num, String str, C963470b4Q c963470b4Q) {
        return new BatchVideoInfoResponse(num, str, c963470b4Q);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchVideoInfoResponse)) {
            return false;
        }
        BatchVideoInfoResponse batchVideoInfoResponse = (BatchVideoInfoResponse) obj;
        return Intrinsics.areEqual(this.errorNum, batchVideoInfoResponse.errorNum) && Intrinsics.areEqual(this.errorTips, batchVideoInfoResponse.errorTips) && Intrinsics.areEqual(this.batchVideoInfo, batchVideoInfoResponse.batchVideoInfo);
    }

    public int hashCode() {
        Integer num = this.errorNum;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.errorTips;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C963470b4Q c963470b4Q = this.batchVideoInfo;
        return iHashCode2 + (c963470b4Q != null ? c963470b4Q.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchVideoInfoResponse(errorNum=");
        sb.append(this.errorNum);
        sb.append(", errorTips=");
        sb.append(this.errorTips);
        sb.append(", batchVideoInfo=");
        sb.append(this.batchVideoInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963470b4Q getBatchVideoInfo() {
        return this.batchVideoInfo;
    }

    public final Integer getErrorNum() {
        return this.errorNum;
    }

    public final String getErrorTips() {
        return this.errorTips;
    }

    public BatchVideoInfoResponse() {
        this(null, null, null);
    }

    public final C1752000vaF getVideoPlayInfo() {
        List<C1752000vaF> listLIZ;
        C963470b4Q c963470b4Q = this.batchVideoInfo;
        if (c963470b4Q != null && (listLIZ = c963470b4Q.LIZ()) != null) {
            return (C1752000vaF) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
        }
        return null;
    }

    public BatchVideoInfoResponse(Integer num, String str, C963470b4Q c963470b4Q) {
        this.errorNum = num;
        this.errorTips = str;
        this.batchVideoInfo = c963470b4Q;
    }
}
