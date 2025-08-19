package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TESplashADRequestResult extends TESplashADBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TESplashADRequestResult(String routeId, String resultType, int i, String errorMsg, long j) {
        super(routeId, resultType, i, errorMsg, j);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }
}
