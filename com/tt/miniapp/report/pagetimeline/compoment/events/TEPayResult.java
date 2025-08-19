package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEPayResult extends TEPayBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEPayResult(String routeId, String orderId, String resultType, String serviceType, int i, String errorMsg) {
        super(routeId, orderId, resultType, serviceType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }
}
