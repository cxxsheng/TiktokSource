package com.bytedance.minigame.merge.appbase.service.protocol.external.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LaunchExternalAppParam {
    public final String appName;
    public final boolean downloadIfNotInstall;
    public final String downloadUrl;
    public final String launchScheme;
    public final String packageName;
    public final boolean showDialog;

    public final String component1() {
        return this.packageName;
    }

    public final String component2() {
        return this.appName;
    }

    public final String component3() {
        return this.launchScheme;
    }

    public final boolean component4() {
        return this.downloadIfNotInstall;
    }

    public final String component5() {
        return this.downloadUrl;
    }

    public final boolean component6() {
        return this.showDialog;
    }

    public final LaunchExternalAppParam copy(String packageName, String appName, String launchScheme, boolean z, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(launchScheme, "launchScheme");
        return new LaunchExternalAppParam(packageName, appName, launchScheme, z, str, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaunchExternalAppParam)) {
            return false;
        }
        LaunchExternalAppParam launchExternalAppParam = (LaunchExternalAppParam) obj;
        return Intrinsics.areEqual(this.packageName, launchExternalAppParam.packageName) && Intrinsics.areEqual(this.appName, launchExternalAppParam.appName) && Intrinsics.areEqual(this.launchScheme, launchExternalAppParam.launchScheme) && this.downloadIfNotInstall == launchExternalAppParam.downloadIfNotInstall && Intrinsics.areEqual(this.downloadUrl, launchExternalAppParam.downloadUrl) && this.showDialog == launchExternalAppParam.showDialog;
    }

    public int hashCode() {
        int iHashCode = ((((((this.packageName.hashCode() * 31) + this.appName.hashCode()) * 31) + this.launchScheme.hashCode()) * 31) + (this.downloadIfNotInstall ? 1231 : 1237)) * 31;
        String str = this.downloadUrl;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.showDialog ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchExternalAppParam(packageName=");
        sb.append(this.packageName);
        sb.append(", appName=");
        sb.append(this.appName);
        sb.append(", launchScheme=");
        sb.append(this.launchScheme);
        sb.append(", downloadIfNotInstall=");
        sb.append(this.downloadIfNotInstall);
        sb.append(", downloadUrl=");
        sb.append(this.downloadUrl);
        sb.append(", showDialog=");
        sb.append(this.showDialog);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LaunchExternalAppParam(String packageName, String appName, String launchScheme, boolean z, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(launchScheme, "launchScheme");
        this.packageName = packageName;
        this.appName = appName;
        this.launchScheme = launchScheme;
        this.downloadIfNotInstall = z;
        this.downloadUrl = str;
        this.showDialog = z2;
    }
}
