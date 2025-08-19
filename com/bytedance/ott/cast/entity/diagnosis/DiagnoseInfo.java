package com.bytedance.ott.cast.entity.diagnosis;

import com.bytedance.ott.cast.entity.trace.TraceNode;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes23.dex */
public final class DiagnoseInfo {
    public final String LIZ;
    public final TraceNode LIZIZ;

    public final String getDescription() {
        return this.LIZ;
    }

    public final TraceNode getTraceNode() {
        return this.LIZIZ;
    }

    public DiagnoseInfo(String str, TraceNode traceNode, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.LIZ = str;
        this.LIZIZ = traceNode;
    }
}
