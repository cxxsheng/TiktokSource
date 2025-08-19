package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Dex2oatOptConfig {
    public final int enable;
    public final int failureCount;
    public final float failureRate;
    public final int installCount;
    public final int loadDexTime;
    public final String strategyConfig;

    public final Dex2oatOptConfig copy(int i, int i2, float f, int i3, int i4, String str) {
        return new Dex2oatOptConfig(i, i2, f, i3, i4, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Dex2oatOptConfig)) {
            return false;
        }
        Dex2oatOptConfig dex2oatOptConfig = (Dex2oatOptConfig) obj;
        return this.enable == dex2oatOptConfig.enable && this.installCount == dex2oatOptConfig.installCount && Float.compare(this.failureRate, dex2oatOptConfig.failureRate) == 0 && this.loadDexTime == dex2oatOptConfig.loadDexTime && this.failureCount == dex2oatOptConfig.failureCount && Intrinsics.areEqual(this.strategyConfig, dex2oatOptConfig.strategyConfig);
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((((this.enable * 31) + this.installCount) * 31) + Float.floatToIntBits(this.failureRate)) * 31) + this.loadDexTime) * 31) + this.failureCount) * 31;
        String str = this.strategyConfig;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dex2oatOptConfig(enable=");
        sb.append(this.enable);
        sb.append(", installCount=");
        sb.append(this.installCount);
        sb.append(", failureRate=");
        sb.append(this.failureRate);
        sb.append(", loadDexTime=");
        sb.append(this.loadDexTime);
        sb.append(", failureCount=");
        sb.append(this.failureCount);
        sb.append(", strategyConfig=");
        sb.append(this.strategyConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEnable() {
        return this.enable;
    }

    public final int getFailureCount() {
        return this.failureCount;
    }

    public final float getFailureRate() {
        return this.failureRate;
    }

    public final int getInstallCount() {
        return this.installCount;
    }

    public final int getLoadDexTime() {
        return this.loadDexTime;
    }

    public final String getStrategyConfig() {
        return this.strategyConfig;
    }

    public Dex2oatOptConfig() {
        this(0, 0, 0.0f, 0, 0, null);
    }

    public Dex2oatOptConfig(int i, int i2, float f, int i3, int i4, String str) {
        this.enable = i;
        this.installCount = i2;
        this.failureRate = f;
        this.loadDexTime = i3;
        this.failureCount = i4;
        this.strategyConfig = str;
    }
}
