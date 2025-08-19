package com.bytedance.ies.bullet.service.monitor.memorywarning;

import X.InterfaceC1521880pb5;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MemoryWarningNotice {
    public static final MemoryWarningNotice INSTANCE = new MemoryWarningNotice();
    public static final Map<String, InterfaceC1521880pb5> LIZ = new LinkedHashMap();

    public final void notify(int i) {
        Map<String, InterfaceC1521880pb5> map = LIZ;
        synchronized (map) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                ((InterfaceC1521880pb5) ((Map.Entry) it.next()).getValue()).onTrimMemory(i);
            }
        }
    }

    public static void LIZ(String containerId, InterfaceC1521880pb5 listener) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map<String, InterfaceC1521880pb5> map = LIZ;
        synchronized (map) {
            if (!map.containsKey(containerId)) {
                map.put(containerId, listener);
            }
        }
    }
}
