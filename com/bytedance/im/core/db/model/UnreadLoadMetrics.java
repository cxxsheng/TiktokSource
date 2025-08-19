package com.bytedance.im.core.db.model;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UnreadLoadMetrics {
    public final ConcurrentHashMap<String, Long> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l = this.LIZ.get(key);
        if (l != null) {
            long jLongValue = l.longValue();
            this.LIZIZ.put(key, Long.valueOf(SystemClock.uptimeMillis() - jLongValue));
        }
    }

    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jUptimeMillis = SystemClock.uptimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("_times");
        String strRelease = StringBuilderCache.release(sb);
        long jLongValue = 1;
        if (this.LIZ.containsKey(key)) {
            ConcurrentHashMap<String, Long> concurrentHashMap = this.LIZ;
            Long l = concurrentHashMap.get(strRelease);
            if (l != null) {
                jLongValue = 1 + l.longValue();
            }
            concurrentHashMap.put(strRelease, Long.valueOf(jLongValue));
        } else {
            this.LIZ.put(strRelease, 1L);
        }
        this.LIZ.put(key, Long.valueOf(jUptimeMillis));
    }
}
