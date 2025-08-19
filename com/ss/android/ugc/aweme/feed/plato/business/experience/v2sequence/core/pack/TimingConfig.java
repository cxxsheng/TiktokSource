package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TimingConfig {
    public final Map<Integer, List<String>> timingFilterKey;
    public final List<Integer> timingType;

    public final TimingConfig copy(List<Integer> timingType, Map<Integer, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(timingType, "timingType");
        return new TimingConfig(timingType, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimingConfig)) {
            return false;
        }
        TimingConfig timingConfig = (TimingConfig) obj;
        return Intrinsics.areEqual(this.timingType, timingConfig.timingType) && Intrinsics.areEqual(this.timingFilterKey, timingConfig.timingFilterKey);
    }

    public int hashCode() {
        int iHashCode = this.timingType.hashCode() * 31;
        Map<Integer, List<String>> map = this.timingFilterKey;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimingConfig(timingType=");
        sb.append(this.timingType);
        sb.append(", timingFilterKey=");
        sb.append(this.timingFilterKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Integer, List<String>> getTimingFilterKey() {
        return this.timingFilterKey;
    }

    public final List<Integer> getTimingType() {
        return this.timingType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimingConfig(List<Integer> timingType, Map<Integer, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(timingType, "timingType");
        this.timingType = timingType;
        this.timingFilterKey = map;
    }
}
