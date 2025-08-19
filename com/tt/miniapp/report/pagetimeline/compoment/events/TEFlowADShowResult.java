package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEFlowADShowResult extends TEFlowADBase {
    public final String flowAdId;

    public final String getFlowAdId() {
        return this.flowAdId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEFlowADShowResult(String routeId, String resultType, String adUnitId, String flowAdId, int i, String errorMsg) {
        super(routeId, adUnitId, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(flowAdId, "flowAdId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.flowAdId = flowAdId;
    }
}
