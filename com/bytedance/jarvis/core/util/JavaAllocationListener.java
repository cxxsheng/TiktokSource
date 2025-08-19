package com.bytedance.jarvis.core.util;

import X.C1258210ijo;
import X.C1258770iki;
import X.C1262180iqD;
import X.InterfaceC1260550ina;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.monitor.collector.PerfMonitorManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class JavaAllocationListener {
    public static long globalPtr;
    public static InterfaceC1260550ina implementation;
    public static final AtomicBoolean registered = new AtomicBoolean();

    public static boolean pause() {
        return unregister(globalPtr);
    }

    public static boolean resume() {
        return register(globalPtr);
    }

    public static void setImplementation(InterfaceC1260550ina interfaceC1260550ina) {
        implementation = interfaceC1260550ina;
    }

    public static synchronized boolean unregister(long j) {
        boolean z = false;
        if (j == 0) {
            return false;
        }
        if (!registered.compareAndSet(true, false) || implementation == null) {
            return false;
        }
        if (C1262180iqD.LJIIIIZZ()) {
            MonitorJni.unregisterJavaAllocMonitor(j);
            z = true;
        }
        return z;
    }

    public static synchronized boolean register(long j) {
        boolean z = false;
        if (j == 0) {
            return false;
        }
        int i = 1;
        if (registered.compareAndSet(false, true)) {
            globalPtr = j;
            InterfaceC1260550ina interfaceC1260550ina = implementation;
            if (interfaceC1260550ina != null) {
                if (((C1258210ijo) interfaceC1260550ina).LIZ.compareAndSet(false, true)) {
                    PerfMonitorManager.loadLibrary(AppContextManager.INSTANCE.getApplicationContext());
                }
                if (C1262180iqD.LJIIIIZZ()) {
                    MonitorJni.registerJavaAllocMonitor(j);
                    z = true;
                } else {
                    i = -1;
                }
                C1258770iki.LIZ = i;
                return z;
            }
        }
        return false;
    }
}
