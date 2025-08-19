package com.bytedance.minigame.merge.appbase.service.protocol.external.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LaunchAppConfig {
    public final String appDownloadUrl;
    public final String appName;
    public final String appPackage;

    public final String component1() {
        return this.appName;
    }

    public final String component2() {
        return this.appPackage;
    }

    public final String component3() {
        return this.appDownloadUrl;
    }

    public final LaunchAppConfig copy(String appName, String appPackage, String str) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        return new LaunchAppConfig(appName, appPackage, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaunchAppConfig)) {
            return false;
        }
        LaunchAppConfig launchAppConfig = (LaunchAppConfig) obj;
        return Intrinsics.areEqual(this.appName, launchAppConfig.appName) && Intrinsics.areEqual(this.appPackage, launchAppConfig.appPackage) && Intrinsics.areEqual(this.appDownloadUrl, launchAppConfig.appDownloadUrl);
    }

    public int hashCode() {
        int iHashCode = ((this.appName.hashCode() * 31) + this.appPackage.hashCode()) * 31;
        String str = this.appDownloadUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchAppConfig(appName=");
        sb.append(this.appName);
        sb.append(", appPackage=");
        sb.append(this.appPackage);
        sb.append(", appDownloadUrl=");
        sb.append(this.appDownloadUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LaunchAppConfig(String appName, String appPackage, String str) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        this.appName = appName;
        this.appPackage = appPackage;
        this.appDownloadUrl = str;
    }
}
