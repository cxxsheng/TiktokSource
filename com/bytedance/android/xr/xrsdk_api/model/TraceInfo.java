package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes31.dex */
public final class TraceInfo {
    public final Long create_time;
    public final Map<String, Long> durations;
    public final Map<String, String> extra_info;
    public final boolean is_from_outer_push;

    public final Long getCreate_time() {
        return this.create_time;
    }

    public final Map<String, Long> getDurations() {
        return this.durations;
    }

    public final Map<String, String> getExtra_info() {
        return this.extra_info;
    }

    public final boolean is_from_outer_push() {
        return this.is_from_outer_push;
    }

    public TraceInfo() {
        this(null, null, null, false);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create_time = ");
        sb.append(this.create_time);
        sb.append(", durations = ");
        sb.append(this.durations);
        sb.append(", extra_info = ");
        sb.append(this.extra_info);
        return StringBuilderCache.release(sb);
    }

    public TraceInfo(Long l, Map<String, Long> map, Map<String, String> map2, boolean z) {
        this.create_time = l;
        this.durations = map;
        this.extra_info = map2;
        this.is_from_outer_push = z;
    }
}
