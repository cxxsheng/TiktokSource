package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HighlightData {

    @SerializedName("highlight_card")
    public final HighlightParams highlightData;

    public final HighlightData copy(HighlightParams highlightParams) {
        return new HighlightData(highlightParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HighlightData) && Intrinsics.areEqual(this.highlightData, ((HighlightData) obj).highlightData);
    }

    public int hashCode() {
        HighlightParams highlightParams = this.highlightData;
        if (highlightParams == null) {
            return 0;
        }
        return highlightParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightData(highlightData=");
        sb.append(this.highlightData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HighlightParams getHighlightData() {
        return this.highlightData;
    }

    public HighlightData() {
        this(null);
    }

    public HighlightData(HighlightParams highlightParams) {
        this.highlightData = highlightParams;
    }
}
