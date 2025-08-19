package com.bytedance.ott.cast.entity.trace;

import com.bytedance.ott.cast.entity.diagnosis.CastDiagnoseService;
import com.bytedance.ott.cast.entity.spi.CastServiceManager;

/* loaded from: classes44.dex */
public final class TraceNodeKt {
    public static final void report(TraceNode traceNode) {
        CastServiceManager castServiceManager = CastServiceManager.INSTANCE;
        TraceService traceService = (TraceService) castServiceManager.getServiceOf(TraceService.class);
        if (traceService != null) {
            traceService.report(traceNode);
        }
        CastDiagnoseService castDiagnoseService = (CastDiagnoseService) castServiceManager.getServiceOf(CastDiagnoseService.class);
        if (castDiagnoseService != null) {
            castDiagnoseService.addTraceNode(traceNode);
        }
    }
}
