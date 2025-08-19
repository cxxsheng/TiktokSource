package com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LogData implements Serializable {

    @SerializedName("caller_id")
    public final String callerId;

    @SerializedName("click_from")
    public final String clickFrom;

    @SerializedName("creative_id")
    public final String creativeId;

    @SerializedName("product_id")
    public final String productId;
    public final String refer;
    public final String tag;

    public final LogData copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new LogData(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogData)) {
            return false;
        }
        LogData logData = (LogData) obj;
        return Intrinsics.areEqual(this.tag, logData.tag) && Intrinsics.areEqual(this.creativeId, logData.creativeId) && Intrinsics.areEqual(this.refer, logData.refer) && Intrinsics.areEqual(this.productId, logData.productId) && Intrinsics.areEqual(this.callerId, logData.callerId) && Intrinsics.areEqual(this.clickFrom, logData.clickFrom);
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creativeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refer;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.callerId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.clickFrom;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogData(tag=");
        sb.append(this.tag);
        sb.append(", creativeId=");
        sb.append(this.creativeId);
        sb.append(", refer=");
        sb.append(this.refer);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", callerId=");
        sb.append(this.callerId);
        sb.append(", clickFrom=");
        sb.append(this.clickFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCallerId() {
        return this.callerId;
    }

    public final String getClickFrom() {
        return this.clickFrom;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRefer() {
        return this.refer;
    }

    public final String getTag() {
        return this.tag;
    }

    public LogData() {
        this("", "", "", "", "", "");
    }

    public LogData(String str, String str2, String str3, String str4, String str5, String str6) {
        this.tag = str;
        this.creativeId = str2;
        this.refer = str3;
        this.productId = str4;
        this.callerId = str5;
        this.clickFrom = str6;
    }
}
