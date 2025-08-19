package com.ss.android.excitingvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AppPkgInfo {

    @SerializedName("developer_name")
    public final String developerName;

    @SerializedName("permission_url")
    public final String permissionUrl;

    @SerializedName("policy_url")
    public final String policyUrl;

    @SerializedName("show_type")
    public final int showType;

    @SerializedName("version_name")
    public final String versionName;

    public final AppPkgInfo copy(String str, String str2, String str3, String str4, int i) {
        return new AppPkgInfo(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppPkgInfo)) {
            return false;
        }
        AppPkgInfo appPkgInfo = (AppPkgInfo) obj;
        return Intrinsics.areEqual(this.developerName, appPkgInfo.developerName) && Intrinsics.areEqual(this.permissionUrl, appPkgInfo.permissionUrl) && Intrinsics.areEqual(this.policyUrl, appPkgInfo.policyUrl) && Intrinsics.areEqual(this.versionName, appPkgInfo.versionName) && this.showType == appPkgInfo.showType;
    }

    public int hashCode() {
        String str = this.developerName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.permissionUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.policyUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.versionName;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.showType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppPkgInfo(developerName=");
        sb.append(this.developerName);
        sb.append(", permissionUrl=");
        sb.append(this.permissionUrl);
        sb.append(", policyUrl=");
        sb.append(this.policyUrl);
        sb.append(", versionName=");
        sb.append(this.versionName);
        sb.append(", showType=");
        sb.append(this.showType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDeveloperName() {
        return this.developerName;
    }

    public final String getPermissionUrl() {
        return this.permissionUrl;
    }

    public final String getPolicyUrl() {
        return this.policyUrl;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public AppPkgInfo() {
        this(null, null, null, null, 0);
    }

    public AppPkgInfo(String str, String str2, String str3, String str4, int i) {
        this.developerName = str;
        this.permissionUrl = str2;
        this.policyUrl = str3;
        this.versionName = str4;
        this.showType = i;
    }
}
