package com.ss.android.ugc.aweme.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AutoCollectCouponResponse implements Serializable {

    @SerializedName("log_extra")
    public final List<Map<String, String>> logExtraList;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("toast")
    public final String toastMsg;

    public final AutoCollectCouponResponse copy(Integer num, String str, String str2, List<? extends Map<String, String>> list) {
        return new AutoCollectCouponResponse(num, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoCollectCouponResponse)) {
            return false;
        }
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        return Intrinsics.areEqual(this.statusCode, autoCollectCouponResponse.statusCode) && Intrinsics.areEqual(this.statusMsg, autoCollectCouponResponse.statusMsg) && Intrinsics.areEqual(this.toastMsg, autoCollectCouponResponse.toastMsg) && Intrinsics.areEqual(this.logExtraList, autoCollectCouponResponse.logExtraList);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.toastMsg;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Map<String, String>> list = this.logExtraList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoCollectCouponResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", toastMsg=");
        sb.append(this.toastMsg);
        sb.append(", logExtraList=");
        sb.append(this.logExtraList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Map<String, String>> getLogExtraList() {
        return this.logExtraList;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public AutoCollectCouponResponse() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AutoCollectCouponResponse(Integer num, String str, String str2, List<? extends Map<String, String>> list) {
        this.statusCode = num;
        this.statusMsg = str;
        this.toastMsg = str2;
        this.logExtraList = list;
    }
}
