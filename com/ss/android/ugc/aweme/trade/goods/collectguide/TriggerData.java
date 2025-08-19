package com.ss.android.ugc.aweme.trade.goods.collectguide;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TriggerData {

    @SerializedName("anchor_view_id")
    public final String anchorViewId;

    @SerializedName("style")
    public final int style;

    @SerializedName("trace_session_id")
    public final String traceSessionId;

    public final TriggerData copy(String str, int i, String str2) {
        return new TriggerData(str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TriggerData)) {
            return false;
        }
        TriggerData triggerData = (TriggerData) obj;
        return Intrinsics.areEqual(this.traceSessionId, triggerData.traceSessionId) && this.style == triggerData.style && Intrinsics.areEqual(this.anchorViewId, triggerData.anchorViewId);
    }

    public int hashCode() {
        String str = this.traceSessionId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.style) * 31;
        String str2 = this.anchorViewId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerData(traceSessionId=");
        sb.append(this.traceSessionId);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", anchorViewId=");
        sb.append(this.anchorViewId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorViewId() {
        return this.anchorViewId;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getTraceSessionId() {
        return this.traceSessionId;
    }

    public TriggerData() {
        this("", 0, "");
    }

    public TriggerData(String str, int i, String str2) {
        this.traceSessionId = str;
        this.style = i;
        this.anchorViewId = str2;
    }
}
