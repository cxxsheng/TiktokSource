package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEInterstitialADBase extends BaseCompTEWithResult {
    public final String adUnitId;

    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", adUnitId=");
        sb.append(this.adUnitId);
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
    public TEInterstitialADBase(String routeId, String adUnitId, String resultType, int i, String errorMsg) {
        super(routeId, CompTimelineType.INTERSTITIAL_AD, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.adUnitId = adUnitId;
    }
}
