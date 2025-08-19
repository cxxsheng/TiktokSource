package com.bytedance.ott.cast.entity.trace;

/* loaded from: classes44.dex */
public interface TraceService {
    void report(TraceNode traceNode);

    void updateTraceReporter(ITraceNodeReporter iTraceNodeReporter);
}
