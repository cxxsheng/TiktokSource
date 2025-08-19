package com.bytedance.lynx.hybrid.resource.intercept;

import X.C1562790qf4;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes26.dex */
public final class GlobalResourceInterceptor {
    public static final GlobalResourceInterceptor INSTANCE = new GlobalResourceInterceptor();
    public static final ConcurrentLinkedQueue<ResourceLoaderMonitor> LIZ = new ConcurrentLinkedQueue<>();
    public static final C1562790qf4 LIZIZ = new C1562790qf4();

    public final void registerMonitor(ResourceLoaderMonitor resourceLoaderMonitor) {
        LIZ.add(resourceLoaderMonitor);
    }
}
