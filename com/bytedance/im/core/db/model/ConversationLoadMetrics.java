package com.bytedance.im.core.db.model;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class ConversationLoadMetrics {
    public final Map<String, Long> LIZ = new ConcurrentHashMap();
    public final Map<String, Long> LIZIZ = new ConcurrentHashMap();
    public Throwable LIZJ;
    public String LIZLLL;

    public void begin(String str) {
        ((ConcurrentHashMap) this.LIZ).put(str, Long.valueOf(SystemClock.uptimeMillis()));
    }

    public void end(String str) {
        Long l = (Long) ((ConcurrentHashMap) this.LIZ).get(str);
        if (l == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ((ConcurrentHashMap) this.LIZIZ).put(str, Long.valueOf(jUptimeMillis - l.longValue()));
    }

    public void save(String str, long j) {
        ((ConcurrentHashMap) this.LIZIZ).put(str, Long.valueOf(j));
    }
}
