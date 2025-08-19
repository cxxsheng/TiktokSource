package com.ss.android.excitingvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AppDownloadInfo {

    @SerializedName("app_icon")
    public final String appIcon;

    @SerializedName("app_install_count")
    public final long appInstallCount;

    @SerializedName("app_install_count_str")
    public final String appInstallCountStr;

    @SerializedName("app_like")
    public final String appLike;

    @SerializedName("app_name")
    public final String appName;

    @SerializedName("avatar_icon")
    public final String avatarIcon;

    @SerializedName("avatar_name")
    public final String avatarName;

    public final AppDownloadInfo copy(String str, long j, String str2, String str3, String str4, String str5, String str6) {
        return new AppDownloadInfo(str, j, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppDownloadInfo)) {
            return false;
        }
        AppDownloadInfo appDownloadInfo = (AppDownloadInfo) obj;
        return Intrinsics.areEqual(this.appIcon, appDownloadInfo.appIcon) && this.appInstallCount == appDownloadInfo.appInstallCount && Intrinsics.areEqual(this.appLike, appDownloadInfo.appLike) && Intrinsics.areEqual(this.appName, appDownloadInfo.appName) && Intrinsics.areEqual(this.avatarIcon, appDownloadInfo.avatarIcon) && Intrinsics.areEqual(this.avatarName, appDownloadInfo.avatarName) && Intrinsics.areEqual(this.appInstallCountStr, appDownloadInfo.appInstallCountStr);
    }

    public int hashCode() {
        String str = this.appIcon;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.appInstallCount;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.appLike;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.avatarIcon;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.avatarName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.appInstallCountStr;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppDownloadInfo(appIcon=");
        sb.append(this.appIcon);
        sb.append(", appInstallCount=");
        sb.append(this.appInstallCount);
        sb.append(", appLike=");
        sb.append(this.appLike);
        sb.append(", appName=");
        sb.append(this.appName);
        sb.append(", avatarIcon=");
        sb.append(this.avatarIcon);
        sb.append(", avatarName=");
        sb.append(this.avatarName);
        sb.append(", appInstallCountStr=");
        sb.append(this.appInstallCountStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppIcon() {
        return this.appIcon;
    }

    public final long getAppInstallCount() {
        return this.appInstallCount;
    }

    public final String getAppInstallCountStr() {
        return this.appInstallCountStr;
    }

    public final String getAppLike() {
        return this.appLike;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAvatarIcon() {
        return this.avatarIcon;
    }

    public final String getAvatarName() {
        return this.avatarName;
    }

    public AppDownloadInfo(String str, long j, String str2, String str3, String str4, String str5, String str6) {
        this.appIcon = str;
        this.appInstallCount = j;
        this.appLike = str2;
        this.appName = str3;
        this.avatarIcon = str4;
        this.avatarName = str5;
        this.appInstallCountStr = str6;
    }
}
