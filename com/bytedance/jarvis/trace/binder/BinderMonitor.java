package com.bytedance.jarvis.trace.binder;

import X.AbstractC1239610iFo;
import X.C1260390inK;
import X.C1260780inx;
import android.content.Context;
import com.bytedance.jarvis.trace.SimpleNativePerfMonitor;

/* loaded from: classes21.dex */
public final class BinderMonitor extends SimpleNativePerfMonitor<BinderMonitorConfig, C1260780inx> {
    public static final BinderMonitor INSTANCE = new BinderMonitor(C1260390inK.LIZ());

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getAsyncConfigs() {
        return null;
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long getCollectorBufferCapacity() {
        return 1024L;
    }

    @Override // X.AbstractC1260740int
    public String getName() {
        return "cprf_jarvis_binder";
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public int getType() {
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getConfigs() {
        long j;
        BinderMonitorConfig binderMonitorConfig = (BinderMonitorConfig) getMonitorConfig();
        long[] jArr = new long[4];
        if (binderMonitorConfig != null) {
            jArr[0] = binderMonitorConfig.getTraceThresholdMs();
            jArr[1] = binderMonitorConfig.getCostThresholdMs();
            long j2 = 1;
            if (binderMonitorConfig.isMainThreadOnly()) {
                j = 1;
            } else {
                j = 0;
            }
            jArr[2] = j;
            if (!binderMonitorConfig.isWithStacktrace()) {
                j2 = 0;
            }
            jArr[3] = j2;
        }
        return jArr;
    }

    public BinderMonitor(Context context) {
        super(context, true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0inx] */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public C1260780inx wrapNativeCollectResult(final Object obj) {
        getName();
        return new AbstractC1239610iFo(obj) { // from class: X.0inx
        };
    }
}
