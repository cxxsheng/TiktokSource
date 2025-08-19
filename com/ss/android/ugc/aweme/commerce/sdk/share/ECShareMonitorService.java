package com.ss.android.ugc.aweme.commerce.sdk.share;

import X.C20663715mi;
import X.C20665115mw;
import X.C20665215mx;
import X.InterfaceC1351100l9d;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECShareMonitorService implements InterfaceC1351100l9d {
    public static final Lazy<ECShareMonitorService> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(81));

    @Override // X.InterfaceC1351100l9d
    public final void LIZIZ() {
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ("share_reflow_monitor");
        if (c20665115mwLIZIZ != null) {
            c20665115mwLIZIZ.LIZLLL();
        }
    }

    @Override // X.InterfaceC1351100l9d
    public final void LIZ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C20665215mx c20665215mx = new C20665215mx("ecom_share_reflow_rate");
        c20665215mx.LIZIZ.putAll(logMap);
        c20665215mx.LJI();
    }

    @Override // X.InterfaceC1351100l9d
    public final void LIZJ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ("share_reflow_monitor");
        if (c20665115mwLIZIZ != null) {
            c20665115mwLIZIZ.LIZ(logMap);
        }
    }

    @Override // X.InterfaceC1351100l9d
    public final void createDurationMonitor(String monitorName, String eventName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C20663715mi.LIZ(monitorName, eventName);
    }

    @Override // X.InterfaceC1351100l9d
    public final void beginMetric(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ(monitorName);
        if (c20665115mwLIZIZ != null) {
            c20665115mwLIZIZ.LIZIZ(name);
        }
    }

    @Override // X.InterfaceC1351100l9d
    public final void endMetric(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ(monitorName);
        if (c20665115mwLIZIZ != null) {
            c20665115mwLIZIZ.LIZJ(name);
        }
    }

    @Override // X.InterfaceC1351100l9d
    public final void endMetricWhenNetError(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ(monitorName);
        if (c20665115mwLIZIZ != null) {
            Log log = Log.INSTANCE;
            String str = c20665115mwLIZIZ.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("endMetricWhenNetError,");
            sb.append(name);
            log.d(str, StringBuilderCache.release(sb));
            Long lRemove = c20665115mwLIZIZ.LIZ.remove(name);
            if (lRemove != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
                if (jCurrentTimeMillis > 0) {
                    HashMap<String, Long> map = c20665115mwLIZIZ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(name);
                    sb2.append("_net_error");
                    map.put(StringBuilderCache.release(sb2), Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
    }
}
