package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEPayCenter extends TEPayBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEPayCenter(String routeId, String orderId, String serviceType) {
        super(routeId, orderId, "", serviceType, 0, "");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
    }
}
