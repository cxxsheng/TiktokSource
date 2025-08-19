package com.bytedance.android.shopping.slice.action.bottombtn;

import X.C0D0I;
import X.C330710Cr4;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PDPBuyWithoutCheckParam implements Serializable {
    public static final C0D0I Companion = new C0D0I();

    @SerializedName("btm_fields")
    public C330710Cr4 btmFields;

    @SerializedName("has_sec_activity")
    public final boolean hasSecActivity;

    @SerializedName("order_url")
    public final String orderUrl;

    @SerializedName("sec_activity_begin_time")
    public final long secActivityBeginTime;

    @SerializedName("sec_activity_end_time")
    public final long secActivityEndTime;

    @SerializedName("update_params")
    public Map<String, ? extends Object> updateParams;

    public final PDPBuyWithoutCheckParam copy(long j, long j2, boolean z, String str, C330710Cr4 c330710Cr4, Map<String, ? extends Object> map) {
        return new PDPBuyWithoutCheckParam(j, j2, z, str, c330710Cr4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PDPBuyWithoutCheckParam)) {
            return false;
        }
        PDPBuyWithoutCheckParam pDPBuyWithoutCheckParam = (PDPBuyWithoutCheckParam) obj;
        return this.secActivityBeginTime == pDPBuyWithoutCheckParam.secActivityBeginTime && this.secActivityEndTime == pDPBuyWithoutCheckParam.secActivityEndTime && this.hasSecActivity == pDPBuyWithoutCheckParam.hasSecActivity && Intrinsics.areEqual(this.orderUrl, pDPBuyWithoutCheckParam.orderUrl) && Intrinsics.areEqual(this.btmFields, pDPBuyWithoutCheckParam.btmFields) && Intrinsics.areEqual(this.updateParams, pDPBuyWithoutCheckParam.updateParams);
    }

    public int hashCode() {
        long j = this.secActivityBeginTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.secActivityEndTime;
        int i2 = (((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.hasSecActivity ? 1231 : 1237)) * 31;
        String str = this.orderUrl;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        C330710Cr4 c330710Cr4 = this.btmFields;
        int iHashCode2 = (iHashCode + (c330710Cr4 == null ? 0 : c330710Cr4.hashCode())) * 31;
        Map<String, ? extends Object> map = this.updateParams;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPBuyWithoutCheckParam(secActivityBeginTime=");
        sb.append(this.secActivityBeginTime);
        sb.append(", secActivityEndTime=");
        sb.append(this.secActivityEndTime);
        sb.append(", hasSecActivity=");
        sb.append(this.hasSecActivity);
        sb.append(", orderUrl=");
        sb.append(this.orderUrl);
        sb.append(", btmFields=");
        sb.append(this.btmFields);
        sb.append(", updateParams=");
        sb.append(this.updateParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C330710Cr4 getBtmFields() {
        return this.btmFields;
    }

    public final boolean getHasSecActivity() {
        return this.hasSecActivity;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final long getSecActivityBeginTime() {
        return this.secActivityBeginTime;
    }

    public final long getSecActivityEndTime() {
        return this.secActivityEndTime;
    }

    public final Map<String, Object> getUpdateParams() {
        return this.updateParams;
    }

    public PDPBuyWithoutCheckParam() {
        this(0L, 0L, false, null, null, null);
    }

    public final boolean secKillActivityOnGoing() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j = this.secActivityBeginTime;
        if (jCurrentTimeMillis <= this.secActivityEndTime && j <= jCurrentTimeMillis && this.hasSecActivity) {
            return true;
        }
        return false;
    }

    public final void setBtmFields(C330710Cr4 c330710Cr4) {
        this.btmFields = c330710Cr4;
    }

    public final void setUpdateParams(Map<String, ? extends Object> map) {
        this.updateParams = map;
    }

    public PDPBuyWithoutCheckParam(long j, long j2, boolean z, String str, C330710Cr4 c330710Cr4, Map<String, ? extends Object> map) {
        this.secActivityBeginTime = j;
        this.secActivityEndTime = j2;
        this.hasSecActivity = z;
        this.orderUrl = str;
        this.btmFields = c330710Cr4;
        this.updateParams = map;
    }
}
