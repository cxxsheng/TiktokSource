package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IpAddress implements Serializable {

    @SerializedName("mobile_v4")
    public final String mobileV4;

    @SerializedName("mobile_v6")
    public final String mobileV6;

    @SerializedName("wifi_v4")
    public final String wifiV4;

    @SerializedName("wifi_v6")
    public final String wifiV6;

    public final IpAddress copy(String str, String str2, String str3, String str4) {
        return new IpAddress(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpAddress)) {
            return false;
        }
        IpAddress ipAddress = (IpAddress) obj;
        return Intrinsics.areEqual(this.wifiV4, ipAddress.wifiV4) && Intrinsics.areEqual(this.wifiV6, ipAddress.wifiV6) && Intrinsics.areEqual(this.mobileV4, ipAddress.mobileV4) && Intrinsics.areEqual(this.mobileV6, ipAddress.mobileV6);
    }

    public int hashCode() {
        String str = this.wifiV4;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.wifiV6;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobileV4;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobileV6;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IpAddress(wifiV4=");
        sb.append(this.wifiV4);
        sb.append(", wifiV6=");
        sb.append(this.wifiV6);
        sb.append(", mobileV4=");
        sb.append(this.mobileV4);
        sb.append(", mobileV6=");
        sb.append(this.mobileV6);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMobileV4() {
        return this.mobileV4;
    }

    public final String getMobileV6() {
        return this.mobileV6;
    }

    public final String getWifiV4() {
        return this.wifiV4;
    }

    public final String getWifiV6() {
        return this.wifiV6;
    }

    public IpAddress() {
        this(null, null, null, null);
    }

    public IpAddress(String str, String str2, String str3, String str4) {
        this.wifiV4 = str;
        this.wifiV6 = str2;
        this.mobileV4 = str3;
        this.mobileV6 = str4;
    }
}
