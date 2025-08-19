package com.bytedance.ies.android.loki_base;

import X.C1519400pX5;
import X.InterfaceC1519220pWn;
import com.bytedance.ies.android.loki_api.component.ComponentSource;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LokiComponentContextHolder {
    public C1519400pX5 LIZ;
    public LokiComponentMonitorSession LIZIZ;
    public ComponentSource LIZJ;
    public InterfaceC1519220pWn LIZLLL;
    public final ILokiContextHolder LJ;
    public final LokiComponentData LJFF;

    public final LokiComponentMonitorSession getComponentMonitorSession() {
        return this.LIZIZ;
    }

    public final void LIZ(ComponentSource value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ = value;
        InterfaceC1519220pWn interfaceC1519220pWn = this.LIZLLL;
        if (interfaceC1519220pWn != null) {
            interfaceC1519220pWn.LIZIZ();
        }
    }

    public LokiComponentContextHolder(ILokiContextHolder commonContextHolder, LokiComponentData lokiComponentData) {
        Intrinsics.checkNotNullParameter(commonContextHolder, "commonContextHolder");
        Intrinsics.checkNotNullParameter(lokiComponentData, "lokiComponentData");
        this.LJ = commonContextHolder;
        this.LJFF = lokiComponentData;
        this.LIZJ = ComponentSource.Unknown;
    }
}
