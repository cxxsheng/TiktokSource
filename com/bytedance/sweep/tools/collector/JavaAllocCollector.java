package com.bytedance.sweep.tools.collector;

import X.C1261760ipX;
import X.C1261800ipb;
import X.C1261940ipp;
import X.C1261960ipr;
import X.C1262070iq2;
import X.C1262130iq8;
import X.C1262160iqB;
import X.C1262180iqD;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS41S1000000_27;
import android.content.Context;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class JavaAllocCollector extends BaseCollector {
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(284));
    public C1262160iqB LJ;

    public final void LJI() {
        C1261800ipb c1261800ipb = this.LIZIZ;
        if (c1261800ipb == null) {
            return;
        }
        Intrinsics.checkNotNull(c1261800ipb);
        if (c1261800ipb.LJI.containsKey(-1)) {
            Gson gson = C1261760ipX.LIZ;
            C1261800ipb c1261800ipb2 = this.LIZIZ;
            Intrinsics.checkNotNull(c1261800ipb2);
            C1261940ipp c1261940ipp = (C1261940ipp) GsonProtectorUtils.fromJson(gson, (String) ((LinkedHashMap) c1261800ipb2.LJI).get(-1), C1261940ipp.class);
            this.LJ = new C1262160iqB(true, c1261940ipp.LIZ(), c1261940ipp.LIZIZ(), c1261940ipp.LIZJ(), c1261940ipp.LIZLLL());
            return;
        }
        this.LIZ = false;
        this.LJ = null;
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void LIZ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LIZ(config);
        LJI();
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector
    public final void LJ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LJ(config);
        LJI();
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void start(String str) {
        C1262160iqB c1262160iqB;
        if (this.LIZIZ == null || (c1262160iqB = this.LJ) == null) {
            return;
        }
        C1261960ipr.LIZ.LIZIZ = c1262160iqB;
        ((ExecutorService) this.LIZLLL.getValue()).execute(new ARunnableS41S1000000_27(str, 0));
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void stop(String str) {
        ((ExecutorService) this.LIZLLL.getValue()).execute(new ARunnableS155S0000000_27(6));
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void LIZJ(Context context, Map map, boolean z) {
        ByteBuffer allocReportInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            C1262130iq8 c1262130iq8 = new C1262070iq2().LIZ;
            if (c1262130iq8 != null) {
                if (PerfMonitorManager.isSoLoaded() && C1262180iqD.LJIIIZ()) {
                    allocReportInfo = MonitorJni.getAllocReportInfo();
                } else {
                    allocReportInfo = null;
                }
                C1262180iqD.LJIIJJI(allocReportInfo, c1262130iq8);
                C1262180iqD.LJIIL(allocReportInfo);
                return;
            }
            return;
        }
        ((ExecutorService) this.LIZLLL.getValue()).execute(new ARunnableS155S0000000_27(5));
    }
}
