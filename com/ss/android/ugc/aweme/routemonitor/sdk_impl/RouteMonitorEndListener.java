package com.ss.android.ugc.aweme.routemonitor.sdk_impl;

import X.AbstractC1253030ibS;
import X.C373601Ql;
import X.C550101yS;
import X.InterfaceC1253100ibZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.route_monitor.api.RouteResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RouteMonitorEndListener implements InterfaceC1253100ibZ {
    public static final RouteMonitorEndListener INSTANCE = new RouteMonitorEndListener();

    @Override // X.InterfaceC1253100ibZ
    public void onRouteMonitorEnd(RouteResult routeResult, AbstractC1253030ibS singleRouteStack) {
        Intrinsics.checkNotNullParameter(routeResult, "routeResult");
        Intrinsics.checkNotNullParameter(singleRouteStack, "singleRouteStack");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRouteMonitorEnd() called with: routeResult = ");
        sb.append(routeResult);
        sb.append(", singleRouteStack = ");
        sb.append(singleRouteStack);
        CrashlyticsWrapper.log(4, "RouteMonitorSdkImpl", StringBuilderCache.release(sb));
        if (!C373601Ql.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setSingleRouteStack ");
            sb2.append(singleRouteStack);
            CrashlyticsWrapper.log("UploaderEventColoringManager", StringBuilderCache.release(sb2));
        }
        C550101yS.LIZIZ = singleRouteStack;
        C550101yS.LIZ = Long.valueOf(System.currentTimeMillis());
    }
}
