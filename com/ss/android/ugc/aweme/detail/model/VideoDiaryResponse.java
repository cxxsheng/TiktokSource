package com.ss.android.ugc.aweme.detail.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoDiaryResponse extends BatchDetailList {

    @SerializedName("data")
    public final VideoDiaryData data;

    @SerializedName("err_no")
    public final Integer errNo;

    @SerializedName("err_tips")
    public final String errTips;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDiaryResponse)) {
            return false;
        }
        VideoDiaryResponse videoDiaryResponse = (VideoDiaryResponse) obj;
        return Intrinsics.areEqual(this.errNo, videoDiaryResponse.errNo) && Intrinsics.areEqual(this.errTips, videoDiaryResponse.errTips) && Intrinsics.areEqual(this.data, videoDiaryResponse.data);
    }

    public final int hashCode() {
        Integer num = this.errNo;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.errTips;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        VideoDiaryData videoDiaryData = this.data;
        return iHashCode2 + (videoDiaryData != null ? videoDiaryData.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoDiaryResponse(errNo=");
        sb.append(this.errNo);
        sb.append(", errTips=");
        sb.append(this.errTips);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoDiaryData LJJLIIIJLJLI() {
        return this.data;
    }

    public VideoDiaryResponse() {
        this(null, null, null);
    }

    public VideoDiaryResponse(Integer num, String str, VideoDiaryData videoDiaryData) {
        this.errNo = num;
        this.errTips = str;
        this.data = videoDiaryData;
    }
}
