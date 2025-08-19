package defpackage;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectUGCIDRequestModel implements Serializable {

    @SerializedName("access_key")
    public final String accessKey;

    @SerializedName("aid")
    public final Integer aid;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final String appVersion;

    @SerializedName("channel")
    public final String channel;

    @SerializedName("device_id")
    public final String deviceId;

    @SerializedName("device_platform")
    public final String devicePlatform;

    @SerializedName("device_type")
    public final String deviceType;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("file_url_type")
    public final int fileUrlType;

    @SerializedName("file_md5")
    public final String md5;

    @SerializedName("os_version")
    public final String osVersion;

    @SerializedName("region")
    public final String region;

    @SerializedName("sdk_version")
    public final String sdkVersion;

    @SerializedName("ugc_file")
    public final String ugcDataUri;

    @SerializedName("ugc_id")
    public final String ugcId;

    public final EffectUGCIDRequestModel copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num, String str10, String str11, String str12, int i, String str13) {
        return new EffectUGCIDRequestModel(str, str2, str3, str4, str5, str6, str7, str8, str9, num, str10, str11, str12, i, str13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectUGCIDRequestModel)) {
            return false;
        }
        EffectUGCIDRequestModel effectUGCIDRequestModel = (EffectUGCIDRequestModel) obj;
        return Intrinsics.areEqual(this.accessKey, effectUGCIDRequestModel.accessKey) && Intrinsics.areEqual(this.sdkVersion, effectUGCIDRequestModel.sdkVersion) && Intrinsics.areEqual(this.appVersion, effectUGCIDRequestModel.appVersion) && Intrinsics.areEqual(this.region, effectUGCIDRequestModel.region) && Intrinsics.areEqual(this.osVersion, effectUGCIDRequestModel.osVersion) && Intrinsics.areEqual(this.channel, effectUGCIDRequestModel.channel) && Intrinsics.areEqual(this.deviceType, effectUGCIDRequestModel.deviceType) && Intrinsics.areEqual(this.devicePlatform, effectUGCIDRequestModel.devicePlatform) && Intrinsics.areEqual(this.deviceId, effectUGCIDRequestModel.deviceId) && Intrinsics.areEqual(this.aid, effectUGCIDRequestModel.aid) && Intrinsics.areEqual(this.effectId, effectUGCIDRequestModel.effectId) && Intrinsics.areEqual(this.ugcId, effectUGCIDRequestModel.ugcId) && Intrinsics.areEqual(this.ugcDataUri, effectUGCIDRequestModel.ugcDataUri) && this.fileUrlType == effectUGCIDRequestModel.fileUrlType && Intrinsics.areEqual(this.md5, effectUGCIDRequestModel.md5);
    }

    public int hashCode() {
        String str = this.accessKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sdkVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.region;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.osVersion;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.channel;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceType;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.devicePlatform;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deviceId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.aid;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.effectId;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.ugcId;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.ugcDataUri;
        int iHashCode13 = (((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.fileUrlType) * 31;
        String str13 = this.md5;
        return iHashCode13 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "EffectUGCIDRequestModel(accessKey=" + this.accessKey + ", sdkVersion=" + this.sdkVersion + ", appVersion=" + this.appVersion + ", region=" + this.region + ", osVersion=" + this.osVersion + ", channel=" + this.channel + ", deviceType=" + this.deviceType + ", devicePlatform=" + this.devicePlatform + ", deviceId=" + this.deviceId + ", aid=" + this.aid + ", effectId=" + this.effectId + ", ugcId=" + this.ugcId + ", ugcDataUri=" + this.ugcDataUri + ", fileUrlType=" + this.fileUrlType + ", md5=" + this.md5 + ')';
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final Integer getAid() {
        return this.aid;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDevicePlatform() {
        return this.devicePlatform;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final int getFileUrlType() {
        return this.fileUrlType;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getRegion() {
        return this.region;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getUgcDataUri() {
        return this.ugcDataUri;
    }

    public final String getUgcId() {
        return this.ugcId;
    }

    public EffectUGCIDRequestModel() {
        this(null, null, null, "cn", Build.VERSION.RELEASE, null, Build.MODEL, "android", null, null, null, null, null, UrlType.Oid.getValue(), null);
    }

    public EffectUGCIDRequestModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num, String str10, String str11, String str12, int i, String str13) {
        this.accessKey = str;
        this.sdkVersion = str2;
        this.appVersion = str3;
        this.region = str4;
        this.osVersion = str5;
        this.channel = str6;
        this.deviceType = str7;
        this.devicePlatform = str8;
        this.deviceId = str9;
        this.aid = num;
        this.effectId = str10;
        this.ugcId = str11;
        this.ugcDataUri = str12;
        this.fileUrlType = i;
        this.md5 = str13;
    }
}
