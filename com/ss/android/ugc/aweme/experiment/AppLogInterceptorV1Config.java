package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AppLogInterceptorV1Config {
    public final boolean disableWhiteSet;
    public final boolean enable;
    public final Set<String> logWhiteSet;

    public final AppLogInterceptorV1Config copy(boolean z, boolean z2, Set<String> set) {
        return new AppLogInterceptorV1Config(z, z2, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppLogInterceptorV1Config)) {
            return false;
        }
        AppLogInterceptorV1Config appLogInterceptorV1Config = (AppLogInterceptorV1Config) obj;
        return this.enable == appLogInterceptorV1Config.enable && this.disableWhiteSet == appLogInterceptorV1Config.disableWhiteSet && Intrinsics.areEqual(this.logWhiteSet, appLogInterceptorV1Config.logWhiteSet);
    }

    public int hashCode() {
        int i = (((this.enable ? 1231 : 1237) * 31) + (this.disableWhiteSet ? 1231 : 1237)) * 31;
        Set<String> set = this.logWhiteSet;
        return i + (set == null ? 0 : set.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppLogInterceptorV1Config(enable=");
        sb.append(this.enable);
        sb.append(", disableWhiteSet=");
        sb.append(this.disableWhiteSet);
        sb.append(", logWhiteSet=");
        sb.append(this.logWhiteSet);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getDisableWhiteSet() {
        return this.disableWhiteSet;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final Set<String> getLogWhiteSet() {
        return this.logWhiteSet;
    }

    public AppLogInterceptorV1Config() {
        this(false, false, SetsKt__SetsKt.emptySet());
    }

    public AppLogInterceptorV1Config(boolean z, boolean z2, Set<String> set) {
        this.enable = z;
        this.disableWhiteSet = z2;
        this.logWhiteSet = set;
    }
}
