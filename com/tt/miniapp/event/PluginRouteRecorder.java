package com.tt.miniapp.event;

import android.os.SystemClock;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PluginRouteRecorder {
    public static final PluginRouteRecorder INSTANCE = new PluginRouteRecorder();
    public static final HashMap<String, Long> routeIds = new HashMap<>();

    public final long getRouteDuration(String str) {
        Long lRemove;
        if (str == null) {
            return -1L;
        }
        HashMap<String, Long> map = routeIds;
        synchronized (map) {
            lRemove = map.remove(str);
        }
        if (lRemove == null) {
            return -1L;
        }
        return SystemClock.elapsedRealtime() - lRemove.longValue();
    }

    public final void recordRouteId(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        HashMap<String, Long> map = routeIds;
        synchronized (map) {
            map.put(routeId, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }
}
