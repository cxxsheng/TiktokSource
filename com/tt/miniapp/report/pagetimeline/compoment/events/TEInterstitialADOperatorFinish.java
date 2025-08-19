package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEInterstitialADOperatorFinish extends TEInterstitialADBase {
    public final String errorType;
    public final String operatorType;

    public final String getErrorType() {
        return this.errorType;
    }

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
        sb.append(", resultType=");
        sb.append(getResultType());
        sb.append(", errorCode=");
        sb.append(getErrorCode());
        sb.append(", errorMsg='");
        sb.append(getErrorMsg());
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEInterstitialADOperatorFinish(String routeId, String adUnitId, String operatorType, String resultType, String errorType, int i, String errorMsg) {
        super(routeId, adUnitId, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(operatorType, "operatorType");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.operatorType = operatorType;
        this.errorType = errorType;
    }
}
