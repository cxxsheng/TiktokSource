package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ValidateInfo implements Serializable {

    @SerializedName("device_id")
    public final String deviceId;

    @SerializedName("device_id_inner")
    public final String deviceIdInner;

    @SerializedName("device_mode")
    public final String deviceMode;

    @SerializedName("device_name")
    public final String deviceName;

    @SerializedName("ip_address")
    public final IpAddress ipAddress;

    @SerializedName("phone_number")
    public final String phoneNumber;

    @SerializedName("third_idfa")
    public final String thirdIdfa;

    @SerializedName("uid")
    public final String uid;

    @SerializedName("user_agent")
    public final String userAgent;

    public final ValidateInfo copy(String str, String str2, String str3, String str4, String str5, IpAddress ipAddress, String str6, String str7, String str8) {
        return new ValidateInfo(str, str2, str3, str4, str5, ipAddress, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValidateInfo)) {
            return false;
        }
        ValidateInfo validateInfo = (ValidateInfo) obj;
        return Intrinsics.areEqual(this.uid, validateInfo.uid) && Intrinsics.areEqual(this.deviceId, validateInfo.deviceId) && Intrinsics.areEqual(this.deviceIdInner, validateInfo.deviceIdInner) && Intrinsics.areEqual(this.phoneNumber, validateInfo.phoneNumber) && Intrinsics.areEqual(this.thirdIdfa, validateInfo.thirdIdfa) && Intrinsics.areEqual(this.ipAddress, validateInfo.ipAddress) && Intrinsics.areEqual(this.userAgent, validateInfo.userAgent) && Intrinsics.areEqual(this.deviceName, validateInfo.deviceName) && Intrinsics.areEqual(this.deviceMode, validateInfo.deviceMode);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceIdInner;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.phoneNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.thirdIdfa;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        IpAddress ipAddress = this.ipAddress;
        int iHashCode6 = (iHashCode5 + (ipAddress == null ? 0 : ipAddress.hashCode())) * 31;
        String str6 = this.userAgent;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deviceMode;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ValidateInfo(uid=");
        sb.append(this.uid);
        sb.append(", deviceId=");
        sb.append(this.deviceId);
        sb.append(", deviceIdInner=");
        sb.append(this.deviceIdInner);
        sb.append(", phoneNumber=");
        sb.append(this.phoneNumber);
        sb.append(", thirdIdfa=");
        sb.append(this.thirdIdfa);
        sb.append(", ipAddress=");
        sb.append(this.ipAddress);
        sb.append(", userAgent=");
        sb.append(this.userAgent);
        sb.append(", deviceName=");
        sb.append(this.deviceName);
        sb.append(", deviceMode=");
        sb.append(this.deviceMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceIdInner() {
        return this.deviceIdInner;
    }

    public final String getDeviceMode() {
        return this.deviceMode;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final IpAddress getIpAddress() {
        return this.ipAddress;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getThirdIdfa() {
        return this.thirdIdfa;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public ValidateInfo() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public ValidateInfo(String str, String str2, String str3, String str4, String str5, IpAddress ipAddress, String str6, String str7, String str8) {
        this.uid = str;
        this.deviceId = str2;
        this.deviceIdInner = str3;
        this.phoneNumber = str4;
        this.thirdIdfa = str5;
        this.ipAddress = ipAddress;
        this.userAgent = str6;
        this.deviceName = str7;
        this.deviceMode = str8;
    }
}
