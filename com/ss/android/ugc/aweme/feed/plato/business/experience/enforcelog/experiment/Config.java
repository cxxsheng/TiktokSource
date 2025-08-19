package com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Config {
    public final boolean enable;
    public final List<String> events;
    public final FrequencyLimit frequencyConfig;
    public final List<String> scenes;

    public final Config copy(boolean z, FrequencyLimit frequencyLimit, List<String> list, List<String> list2) {
        return new Config(z, frequencyLimit, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        return this.enable == config.enable && Intrinsics.areEqual(this.frequencyConfig, config.frequencyConfig) && Intrinsics.areEqual(this.events, config.events) && Intrinsics.areEqual(this.scenes, config.scenes);
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        FrequencyLimit frequencyLimit = this.frequencyConfig;
        int iHashCode = (i + (frequencyLimit == null ? 0 : frequencyLimit.hashCode())) * 31;
        List<String> list = this.events;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.scenes;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.enable);
        sb.append(", frequencyConfig=");
        sb.append(this.frequencyConfig);
        sb.append(", events=");
        sb.append(this.events);
        sb.append(", scenes=");
        sb.append(this.scenes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getEvents() {
        return this.events;
    }

    public final FrequencyLimit getFrequencyConfig() {
        return this.frequencyConfig;
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public Config() {
        this(false, null, null, null);
    }

    public Config(boolean z, FrequencyLimit frequencyLimit, List<String> list, List<String> list2) {
        this.enable = z;
        this.frequencyConfig = frequencyLimit;
        this.events = list;
        this.scenes = list2;
    }
}
