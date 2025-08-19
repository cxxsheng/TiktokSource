package com.tt.miniapp.report.pagetimeline.compoment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class BaseCompTEWithResult extends BaseCompTimelineEvent {
    public final int errorCode;
    public final String errorMsg;
    public final String resultType;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getResultType() {
        return this.resultType;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", type=");
        sb.append(getType());
        sb.append(", resultType=");
        sb.append(this.resultType);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMsg='");
        sb.append(this.errorMsg);
        sb.append("', timestamp=");
        sb.append(getTimestamp());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCompTEWithResult(String routeId, CompTimelineType type, String resultType, int i, String errorMsg) {
        super(routeId, type);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.resultType = resultType;
        this.errorCode = i;
        this.errorMsg = errorMsg;
    }
}
