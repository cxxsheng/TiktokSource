package com.bytedance.im.core.utils.aggregation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConvMemberListManualTriggerTask extends BaseAggregationTask {
    public final Conversation LIZ;
    public final IRequestListener<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetConvMemberListManualTriggerTask)) {
            return false;
        }
        GetConvMemberListManualTriggerTask getConvMemberListManualTriggerTask = (GetConvMemberListManualTriggerTask) obj;
        return Intrinsics.areEqual(this.LIZ, getConvMemberListManualTriggerTask.LIZ) && Intrinsics.areEqual(this.LIZIZ, getConvMemberListManualTriggerTask.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IRequestListener<String> iRequestListener = this.LIZIZ;
        return iHashCode + (iRequestListener == null ? 0 : iRequestListener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetConvMemberListManualTriggerTask(conversation=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.utils.aggregation.BaseAggregationTask
    public final AggregationTrigger LIZ() {
        return AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST;
    }

    public GetConvMemberListManualTriggerTask(Conversation conversation, IRequestListener<String> iRequestListener) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ = conversation;
        this.LIZIZ = iRequestListener;
    }
}
