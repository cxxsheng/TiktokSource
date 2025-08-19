package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEPayBase extends BaseCompTEWithResult {
    public final String orderId;
    public final String serviceType;

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(", resultType=");
        sb.append(getResultType());
        sb.append(", serviceType=");
        sb.append(this.serviceType);
        sb.append(", errorCode=");
        sb.append(getErrorCode());
        sb.append(", errorMsg='");
        sb.append(getErrorMsg());
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEPayBase(String routeId, String orderId, String resultType, String serviceType, int i, String errorMsg) {
        super(routeId, CompTimelineType.PAYMENT, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.orderId = orderId;
        this.serviceType = serviceType;
    }
}
