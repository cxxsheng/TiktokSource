package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppInfo implements Serializable {

    @SerializedName("app_base_info")
    public final String appBaseInfo;

    @SerializedName("app_custom_info")
    public final String appCustomInfo;

    public final AppInfo copy(String str, String str2) {
        return new AppInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppInfo)) {
            return false;
        }
        AppInfo appInfo = (AppInfo) obj;
        return Intrinsics.areEqual(this.appBaseInfo, appInfo.appBaseInfo) && Intrinsics.areEqual(this.appCustomInfo, appInfo.appCustomInfo);
    }

    public int hashCode() {
        String str = this.appBaseInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appCustomInfo;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfo(appBaseInfo=");
        sb.append(this.appBaseInfo);
        sb.append(", appCustomInfo=");
        sb.append(this.appCustomInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppBaseInfo() {
        return this.appBaseInfo;
    }

    public final String getAppCustomInfo() {
        return this.appCustomInfo;
    }

    public AppInfo() {
        this(null, null);
    }

    public AppInfo(String str, String str2) {
        this.appBaseInfo = str;
        this.appCustomInfo = str2;
    }
}
