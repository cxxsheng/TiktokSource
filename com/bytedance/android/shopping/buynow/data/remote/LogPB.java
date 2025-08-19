package com.bytedance.android.shopping.buynow.data.remote;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LogPB implements Serializable {

    @SerializedName("server_timing")
    public final Map<String, Long> serverTiming;

    public final LogPB copy(Map<String, Long> map) {
        return new LogPB(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LogPB) && Intrinsics.areEqual(this.serverTiming, ((LogPB) obj).serverTiming);
    }

    public int hashCode() {
        Map<String, Long> map = this.serverTiming;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogPB(serverTiming=");
        sb.append(this.serverTiming);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Long> getServerTiming() {
        return this.serverTiming;
    }

    public LogPB() {
        this(null);
    }

    public LogPB(Map<String, Long> map) {
        this.serverTiming = map;
    }
}
