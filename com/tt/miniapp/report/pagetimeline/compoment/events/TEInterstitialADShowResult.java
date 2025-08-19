package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEInterstitialADShowResult extends TEInterstitialADBase {
    public final String errorType;

    public final String getErrorType() {
        return this.errorType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEInterstitialADShowResult(String routeId, String adUnitId, String resultType, int i, String errorType, String errorMsg) {
        super(routeId, adUnitId, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.errorType = errorType;
    }
}
