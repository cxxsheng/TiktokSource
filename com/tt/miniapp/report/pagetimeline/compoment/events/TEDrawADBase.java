package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEDrawADBase extends BaseCompTEWithResult {
    public final String adUnitId;
    public final int componentId;

    public final String getAdUnitId() {
        return this.adUnitId;
    }

    public final int getComponentId() {
        return this.componentId;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", adUnitId=");
        sb.append(this.adUnitId);
        sb.append(", componentId=");
        sb.append(this.componentId);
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
    public TEDrawADBase(String routeId, String adUnitId, int i, String resultType, int i2, String errorMsg) {
        super(routeId, CompTimelineType.DRAW_STREAM_AD, resultType, i2, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.adUnitId = adUnitId;
        this.componentId = i;
    }
}
