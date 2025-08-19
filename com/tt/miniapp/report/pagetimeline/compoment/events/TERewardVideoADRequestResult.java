package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TERewardVideoADRequestResult extends TERewardVideoADBase {
    public final long duration;

    public final long getDuration() {
        return this.duration;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADBase, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", adUnitId=");
        sb.append(getAdUnitId());
        sb.append(", resultType=");
        sb.append(getResultType());
        sb.append(", errorCode=");
        sb.append(getErrorCode());
        sb.append(", errorMsg='");
        sb.append(getErrorMsg());
        sb.append("', duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TERewardVideoADRequestResult(String routeId, String adUnitId, String resultType, int i, String errorMsg, long j) {
        super(routeId, adUnitId, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.duration = j;
    }
}
