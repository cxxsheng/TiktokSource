package com.ss.android.ugc.aweme.im.sdk.monitor;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImMonitorHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(257));

    public static MonitorData LIZ(String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        return (MonitorData) ((ConcurrentHashMap) LIZ.getValue()).get(eventKey);
    }

    public static void LIZIZ(final String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        ((ConcurrentHashMap) LIZ.getValue()).put(eventKey, new MonitorData() { // from class: com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper$newMonitor$monitor$1
            @Override // com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData
            public String monitorEventKey() {
                return eventKey;
            }
        });
    }

    public static void LIZJ(String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        ((ConcurrentHashMap) LIZ.getValue()).remove(eventKey);
    }
}
