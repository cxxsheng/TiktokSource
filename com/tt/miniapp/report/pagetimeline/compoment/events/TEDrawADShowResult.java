package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEDrawADShowResult extends TEDrawADBase {
    public final int hasPreloadCache;
    public final int hasRequestCache;
    public final String showType;

    public final int getHasPreloadCache() {
        return this.hasPreloadCache;
    }

    public final int getHasRequestCache() {
        return this.hasRequestCache;
    }

    public final String getShowType() {
        return this.showType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEDrawADShowResult(String routeId, String adUnitId, int i, String resultType, int i2, String errorMsg, int i3, int i4, String showType) {
        super(routeId, adUnitId, i, resultType, i2, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(showType, "showType");
        this.hasRequestCache = i3;
        this.hasPreloadCache = i4;
        this.showType = showType;
    }
}
