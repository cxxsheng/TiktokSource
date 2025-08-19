package com.ss.android.ugc.aweme.external;

import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.ss.android.ugc.aweme.property.ToolRecordFirstFrameTrace;
import com.ss.android.ugc.aweme.services.performance.ITraceReportService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class TraceReportService implements ITraceReportService {
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(800));

    @Override // com.ss.android.ugc.aweme.services.performance.ITraceReportService
    public final void start() {
        if (!((Boolean) ToolRecordFirstFrameTrace.LIZ.getValue()).booleanValue() || this.LIZ) {
            return;
        }
        this.LIZ = true;
        SceneMonitor sceneMonitor = (SceneMonitor) this.LIZIZ.getValue();
        if (sceneMonitor != null) {
            sceneMonitor.LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ITraceReportService
    public final void stop() {
        if (!((Boolean) ToolRecordFirstFrameTrace.LIZ.getValue()).booleanValue() || !this.LIZ) {
            return;
        }
        this.LIZ = false;
        SceneMonitor sceneMonitor = (SceneMonitor) this.LIZIZ.getValue();
        if (sceneMonitor != null) {
            sceneMonitor.LJIILLIIL();
        }
    }
}
