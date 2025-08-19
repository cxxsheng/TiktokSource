package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEInterstitialADRequestResult extends TEInterstitialADBase {
    public final long duration;

    public final long getDuration() {
        return this.duration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEInterstitialADRequestResult(String routeId, String adUnitId, String resultType, int i, String errorMsg, long j) {
        super(routeId, adUnitId, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.duration = j;
    }
}
