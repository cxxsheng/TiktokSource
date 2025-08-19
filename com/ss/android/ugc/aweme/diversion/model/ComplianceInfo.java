package com.ss.android.ugc.aweme.diversion.model;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ComplianceInfo {

    @SerializedName("AppID")
    public final String appId;

    @SerializedName("AppName")
    public final String appName;

    @SerializedName("CacheLevel")
    public final int cacheLevel;

    @SerializedName("ChannelName")
    public final String channelName;

    @SerializedName("DeveloperInfo")
    public final String developerInfo;

    @SerializedName("DisplayName")
    public final String displayName;

    @SerializedName("FeatureDescName")
    public final String featureDescName;

    @SerializedName("FeatureDescURL")
    public final String featureDescURL;

    @SerializedName("IconURL")
    public final String iconURL;

    @SerializedName("OS")
    public final String os;

    @SerializedName("PrivacyPolicyName")
    public final String privacyPolicyName;

    @SerializedName("PrivacyPolicyURL")
    public final String privacyPolicyURL;

    @SerializedName("PrivilegeListName")
    public final String privilegeListName;

    @SerializedName("PrivilegeListURL")
    public final String privilegeListURL;

    @SerializedName("Token")
    public final String token;

    @SerializedName("UpdatedTime")
    public final String updatedTime;

    @SerializedName("VersionCode")
    public final String versionCode;

    @SerializedName("VersionName")
    public final String versionName;

    public final ComplianceInfo copy(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        return new ComplianceInfo(str, str2, i, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComplianceInfo)) {
            return false;
        }
        ComplianceInfo complianceInfo = (ComplianceInfo) obj;
        return Intrinsics.areEqual(this.appId, complianceInfo.appId) && Intrinsics.areEqual(this.appName, complianceInfo.appName) && this.cacheLevel == complianceInfo.cacheLevel && Intrinsics.areEqual(this.channelName, complianceInfo.channelName) && Intrinsics.areEqual(this.developerInfo, complianceInfo.developerInfo) && Intrinsics.areEqual(this.displayName, complianceInfo.displayName) && Intrinsics.areEqual(this.iconURL, complianceInfo.iconURL) && Intrinsics.areEqual(this.os, complianceInfo.os) && Intrinsics.areEqual(this.privacyPolicyName, complianceInfo.privacyPolicyName) && Intrinsics.areEqual(this.privacyPolicyURL, complianceInfo.privacyPolicyURL) && Intrinsics.areEqual(this.privilegeListName, complianceInfo.privilegeListName) && Intrinsics.areEqual(this.privilegeListURL, complianceInfo.privilegeListURL) && Intrinsics.areEqual(this.token, complianceInfo.token) && Intrinsics.areEqual(this.updatedTime, complianceInfo.updatedTime) && Intrinsics.areEqual(this.versionCode, complianceInfo.versionCode) && Intrinsics.areEqual(this.versionName, complianceInfo.versionName) && Intrinsics.areEqual(this.featureDescName, complianceInfo.featureDescName) && Intrinsics.areEqual(this.featureDescURL, complianceInfo.featureDescURL);
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appName;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.cacheLevel) * 31;
        String str3 = this.channelName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.developerInfo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.displayName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.iconURL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.os;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.privacyPolicyName;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.privacyPolicyURL;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.privilegeListName;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.privilegeListURL;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.token;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.updatedTime;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.versionCode;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.versionName;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.featureDescName;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.featureDescURL;
        return iHashCode16 + (str17 != null ? str17.hashCode() : 0);
    }

    public String toString() {
        return O.C("ComplianceInfo(appId=", this.appId, ", appName=", this.appName, ", cacheLevel=", Integer.valueOf(this.cacheLevel), ", channelName=", this.channelName, ", developerInfo=", this.developerInfo, ", displayName=", this.displayName, ", iconURL=", this.iconURL, ", os=", this.os, ", privacyPolicyName=", this.privacyPolicyName, ", privacyPolicyURL=", this.privacyPolicyURL, ", privilegeListName=", this.privilegeListName, ", privilegeListURL=", this.privilegeListURL, ", token=", this.token, ", updatedTime=", this.updatedTime, ", versionCode=", this.versionCode, ", versionName=", this.versionName, ", featureDescName=", this.featureDescName, ", featureDescURL=", this.featureDescURL, ')');
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getCacheLevel() {
        return this.cacheLevel;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getDeveloperInfo() {
        return this.developerInfo;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getFeatureDescName() {
        return this.featureDescName;
    }

    public final String getFeatureDescURL() {
        return this.featureDescURL;
    }

    public final String getIconURL() {
        return this.iconURL;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getPrivacyPolicyName() {
        return this.privacyPolicyName;
    }

    public final String getPrivacyPolicyURL() {
        return this.privacyPolicyURL;
    }

    public final String getPrivilegeListName() {
        return this.privilegeListName;
    }

    public final String getPrivilegeListURL() {
        return this.privilegeListURL;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUpdatedTime() {
        return this.updatedTime;
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public ComplianceInfo() {
        this("", "", 0, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "");
    }

    public ComplianceInfo(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        this.appId = str;
        this.appName = str2;
        this.cacheLevel = i;
        this.channelName = str3;
        this.developerInfo = str4;
        this.displayName = str5;
        this.iconURL = str6;
        this.os = str7;
        this.privacyPolicyName = str8;
        this.privacyPolicyURL = str9;
        this.privilegeListName = str10;
        this.privilegeListURL = str11;
        this.token = str12;
        this.updatedTime = str13;
        this.versionCode = str14;
        this.versionName = str15;
        this.featureDescName = str16;
        this.featureDescURL = str17;
    }
}
