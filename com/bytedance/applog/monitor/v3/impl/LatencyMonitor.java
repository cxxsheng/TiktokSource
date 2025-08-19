package com.bytedance.applog.monitor.v3.impl;

import X.C20468814wN;
import android.util.Pair;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LatencyMonitor {
    public boolean LIZ = true;
    public final Map<String, C20468814wN> LIZIZ = new ConcurrentHashMap();

    public enum EventLatencyScope {
        l_0_60,
        l_0_1,
        l_1_10,
        l_10_20,
        l_20_30,
        l_30_40,
        l_40_50,
        l_50_60,
        l_60_120,
        l_120_
    }

    public final Pair<Map<String, JSONObject>, Long> LIZ(long j) {
        if (this.LIZ && !((ConcurrentHashMap) this.LIZIZ).isEmpty()) {
            HashMap map = new HashMap();
            synchronized (this.LIZIZ) {
                for (String str : ((ConcurrentHashMap) this.LIZIZ).keySet()) {
                    C20468814wN c20468814wN = (C20468814wN) ((ConcurrentHashMap) this.LIZIZ).remove(str);
                    if (c20468814wN != null) {
                        map.put(str, c20468814wN.LIZ());
                        j -= 231;
                        if (j <= 0) {
                            break;
                        }
                    }
                }
            }
            return new Pair<>(map, Long.valueOf(j));
        }
        return new Pair<>(null, Long.valueOf(j));
    }

    public final void LIZIZ(int i, StageEventType stageEventType, int i2) {
        EventLatencyScope eventLatencyScope;
        if (i2 <= 1) {
            eventLatencyScope = EventLatencyScope.l_0_1;
        } else if (i2 <= 10) {
            eventLatencyScope = EventLatencyScope.l_1_10;
        } else if (i2 <= 20) {
            eventLatencyScope = EventLatencyScope.l_10_20;
        } else if (i2 <= 30) {
            eventLatencyScope = EventLatencyScope.l_20_30;
        } else if (i2 <= 40) {
            eventLatencyScope = EventLatencyScope.l_30_40;
        } else if (i2 <= 50) {
            eventLatencyScope = EventLatencyScope.l_40_50;
        } else if (i2 <= 60) {
            eventLatencyScope = EventLatencyScope.l_50_60;
        } else if (i2 <= 120) {
            eventLatencyScope = EventLatencyScope.l_60_120;
        } else {
            eventLatencyScope = EventLatencyScope.l_120_;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_");
        sb.append(stageEventType.toString());
        sb.append("_");
        sb.append(eventLatencyScope.toString());
        String strRelease = StringBuilderCache.release(sb);
        synchronized (this.LIZIZ) {
            C20468814wN c20468814wN = (C20468814wN) ((ConcurrentHashMap) this.LIZIZ).get(strRelease);
            if (c20468814wN == null) {
                c20468814wN = new C20468814wN();
                c20468814wN.LIZLLL = eventLatencyScope;
                c20468814wN.LIZJ = stageEventType;
                c20468814wN.LIZIZ = i;
                ((ConcurrentHashMap) this.LIZIZ).put(strRelease, c20468814wN);
            }
            c20468814wN.LIZ++;
        }
    }
}
