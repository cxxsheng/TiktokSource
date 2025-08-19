package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEDrawADMannorShowResult extends TEDrawADBase {
    public final String showType;

    public final String getShowType() {
        return this.showType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEDrawADMannorShowResult(String routeId, String adUnitId, int i, String resultType, int i2, String errorMsg, String showType) {
        super(routeId, adUnitId, i, resultType, i2, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(showType, "showType");
        this.showType = showType;
    }
}
