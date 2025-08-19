package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEInterstitialADOperatorStart extends TEInterstitialADBase {
    public final String operatorType;

    public final String getOperatorType() {
        return this.operatorType;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADBase, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", adUnitId=");
        sb.append(getAdUnitId());
        sb.append(", operatorType=");
        sb.append(this.operatorType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEInterstitialADOperatorStart(String routeId, String adUnitId, String operatorType) {
        super(routeId, adUnitId, "", 0, "");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(operatorType, "operatorType");
        this.operatorType = operatorType;
    }
}
