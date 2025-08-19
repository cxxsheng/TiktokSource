package com.bytedance.android.shopping.monitor;

import com.bytedance.android.shopping.api.IMonitorService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.crash.Npth;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MonitorService implements IMonitorService {
    public static final Lazy<MonitorService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(421));
    public final HashMap<String, FpsTracer> LIZ = new HashMap<>();

    @Override // com.bytedance.android.shopping.api.IMonitorService
    public final void startPerformanceMonitor(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ApmAgent.addPerfTag("e_commerce", tag);
    }

    @Override // com.bytedance.android.shopping.api.IMonitorService
    public final void stopPerformanceMonitor(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ApmAgent.removePerfTag("e_commerce", tag);
    }

    @Override // com.bytedance.android.shopping.api.IMonitorService
    public final void startExceptionMonitor(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        HashMap map = new HashMap();
        map.put("e_commerce", tag);
        Npth.addTags(map);
    }

    @Override // com.bytedance.android.shopping.api.IMonitorService
    public final void startFpsMonitor(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        FpsTracer fpsTracer = this.LIZ.get(tag);
        if (fpsTracer == null) {
            fpsTracer = new FpsTracer(tag);
            this.LIZ.put(tag, fpsTracer);
        }
        fpsTracer.start();
    }

    @Override // com.bytedance.android.shopping.api.IMonitorService
    public final void stopExceptionMonitor(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        HashMap map = new HashMap();
        map.put("e_commerce", tag);
        Npth.addTags(map);
    }

    @Override // com.bytedance.android.shopping.api.IMonitorService
    public final void stopFpsMonitor(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        FpsTracer fpsTracer = this.LIZ.get(tag);
        if (fpsTracer != null) {
            fpsTracer.stop();
        }
    }
}
