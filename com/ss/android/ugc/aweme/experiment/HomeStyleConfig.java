package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HomeStyleConfig {
    public final boolean fixSplashCleanMode;
    public final int liveDataDelay;
    public final long maxDelayTime;
    public final int noCacheVideoTrigger;
    public final long resumeDelayTime;
    public final boolean skipSplash;
    public final List<BusinessStyleConfig> styles;
    public final int timeoutTrigger;

    public final HomeStyleConfig copy(List<BusinessStyleConfig> list, long j, int i, int i2, long j2, boolean z, boolean z2, int i3) {
        return new HomeStyleConfig(list, j, i, i2, j2, z, z2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeStyleConfig)) {
            return false;
        }
        HomeStyleConfig homeStyleConfig = (HomeStyleConfig) obj;
        return Intrinsics.areEqual(this.styles, homeStyleConfig.styles) && this.maxDelayTime == homeStyleConfig.maxDelayTime && this.liveDataDelay == homeStyleConfig.liveDataDelay && this.timeoutTrigger == homeStyleConfig.timeoutTrigger && this.resumeDelayTime == homeStyleConfig.resumeDelayTime && this.skipSplash == homeStyleConfig.skipSplash && this.fixSplashCleanMode == homeStyleConfig.fixSplashCleanMode && this.noCacheVideoTrigger == homeStyleConfig.noCacheVideoTrigger;
    }

    public int hashCode() {
        List<BusinessStyleConfig> list = this.styles;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.maxDelayTime;
        int i = ((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.liveDataDelay) * 31) + this.timeoutTrigger) * 31;
        long j2 = this.resumeDelayTime;
        return ((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.skipSplash ? 1231 : 1237)) * 31) + (this.fixSplashCleanMode ? 1231 : 1237)) * 31) + this.noCacheVideoTrigger;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeStyleConfig(styles=");
        sb.append(this.styles);
        sb.append(", maxDelayTime=");
        sb.append(this.maxDelayTime);
        sb.append(", liveDataDelay=");
        sb.append(this.liveDataDelay);
        sb.append(", timeoutTrigger=");
        sb.append(this.timeoutTrigger);
        sb.append(", resumeDelayTime=");
        sb.append(this.resumeDelayTime);
        sb.append(", skipSplash=");
        sb.append(this.skipSplash);
        sb.append(", fixSplashCleanMode=");
        sb.append(this.fixSplashCleanMode);
        sb.append(", noCacheVideoTrigger=");
        sb.append(this.noCacheVideoTrigger);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getFixSplashCleanMode() {
        return this.fixSplashCleanMode;
    }

    public final int getLiveDataDelay() {
        return this.liveDataDelay;
    }

    public final long getMaxDelayTime() {
        return this.maxDelayTime;
    }

    public final int getNoCacheVideoTrigger() {
        return this.noCacheVideoTrigger;
    }

    public final long getResumeDelayTime() {
        return this.resumeDelayTime;
    }

    public final boolean getSkipSplash() {
        return this.skipSplash;
    }

    public final List<BusinessStyleConfig> getStyles() {
        return this.styles;
    }

    public final int getTimeoutTrigger() {
        return this.timeoutTrigger;
    }

    public HomeStyleConfig() {
        this(null, 2000L, 0, 0, 1000L, false, false, 0);
    }

    public HomeStyleConfig(List<BusinessStyleConfig> list, long j, int i, int i2, long j2, boolean z, boolean z2, int i3) {
        this.styles = list;
        this.maxDelayTime = j;
        this.liveDataDelay = i;
        this.timeoutTrigger = i2;
        this.resumeDelayTime = j2;
        this.skipSplash = z;
        this.fixSplashCleanMode = z2;
        this.noCacheVideoTrigger = i3;
    }
}
