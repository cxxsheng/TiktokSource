package com.bytedance.android.shopping.orderlist.common.monitor.fps;

import X.C0E24;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS63S0001000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonDropFrameMonitor {
    public final Map<String, Object> LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public final C0E24 LIZLLL;

    public final void LIZ() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZLLL.start();
    }

    public final void LIZIZ() {
        if (!this.LIZIZ) {
            return;
        }
        int iIdentityHashCode = System.identityHashCode(this.LIZLLL);
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderCommonFpsMonitor", new ALambdaS63S0001000_4(iIdentityHashCode, 6));
        for (Map.Entry<String, Object> entry : this.LIZ.entrySet()) {
            this.LIZLLL.LIZ(entry.getValue(), entry.getKey());
        }
        int i = this.LIZJ;
        if (i < 0) {
            this.LIZLLL.LIZ(Integer.valueOf(-i), "dScrollY");
            this.LIZLLL.LIZ(0, "operator_type");
        } else {
            this.LIZLLL.LIZ(Integer.valueOf(i), "dScrollY");
            this.LIZLLL.LIZ(1, "operator_type");
        }
        this.LIZLLL.stop();
        this.LIZJ = 0;
        this.LIZIZ = false;
    }

    public /* synthetic */ OrderCommonDropFrameMonitor(MonitorScenes monitorScenes, String str) {
        this(monitorScenes, str, new LinkedHashMap());
    }

    public OrderCommonDropFrameMonitor(MonitorScenes scene, String str, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(scene, str, null);
        companion.getClass();
        this.LIZLLL = FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper);
    }
}
