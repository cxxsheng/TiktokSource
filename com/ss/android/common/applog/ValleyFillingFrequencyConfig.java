package com.ss.android.common.applog;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ValleyFillingFrequencyConfig {
    public final boolean enable;
    public final List<Range> rangeConfig;

    public final ValleyFillingFrequencyConfig copy(boolean z, List<Range> list) {
        return new ValleyFillingFrequencyConfig(z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValleyFillingFrequencyConfig)) {
            return false;
        }
        ValleyFillingFrequencyConfig valleyFillingFrequencyConfig = (ValleyFillingFrequencyConfig) obj;
        return this.enable == valleyFillingFrequencyConfig.enable && Intrinsics.areEqual(this.rangeConfig, valleyFillingFrequencyConfig.rangeConfig);
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<Range> list = this.rangeConfig;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ValleyFillingFrequencyConfig(enable=");
        sb.append(this.enable);
        sb.append(", rangeConfig=");
        sb.append(this.rangeConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<Range> getRangeConfig() {
        return this.rangeConfig;
    }

    public ValleyFillingFrequencyConfig() {
        this(false, null);
    }

    public ValleyFillingFrequencyConfig(boolean z, List<Range> list) {
        this.enable = z;
        this.rangeConfig = list;
    }
}
