package com.bytedance.kmp.performance;

import X.C594002Df;
import X.InterfaceC390490FCq;
import Y.AObjectS141S0000000_51;
import Y.AObjectS276S0000000_8;
import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import com.bytedance.kmp.performance.model.KPerfMemoryData;
import com.bytedance.kmp.performance.model.KPerfPageLoadMetrics;
import com.bytedance.kmp.performance.model.PerformanceMetrics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes48.dex */
public final class SimpleKPerfReporter implements InterfaceC390490FCq {
    public final Function2<String, String, Unit> LIZ;

    public SimpleKPerfReporter(AObjectS276S0000000_8 reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.LIZ = reporter;
    }

    @Override // X.InterfaceC390490FCq
    public final void LIZ(KPerfPageLoadMetrics data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SimpleKPerfReporter$reportFirstFrame$$inlined$launchPerformanceReport$1(this, "kmp_compose_first_frame_duration", data, null), 3, null);
    }

    @Override // X.InterfaceC390490FCq
    public final void LIZJ(KPerfMemoryData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SimpleKPerfReporter$reportMemoryInfo$$inlined$launchPerformanceReport$1(this, "kmp_compose_memory_info", data, null), 3, null);
    }

    @Override // X.InterfaceC390490FCq
    public final void LIZLLL(KPerfPageLoadMetrics data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SimpleKPerfReporter$reportUpdateFrame$$inlined$launchPerformanceReport$1(this, "kmp_compose_update_duration", data, null), 3, null);
    }

    @Override // X.InterfaceC390490FCq
    public final void LIZIZ(PerformanceMetrics data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<KPerfFrameTraceData> list = data.LJJIIJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            KPerfFrameTraceData kPerfFrameTraceData = (KPerfFrameTraceData) obj;
            int i = 1000000 / kPerfFrameTraceData.LIZLLL;
            if (kPerfFrameTraceData.LIZIZ > i || kPerfFrameTraceData.LIZJ > i) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            data.LIZLLL = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(6));
            data.LIZIZ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(8));
            data.LIZJ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(15));
            data.LJ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(16));
            data.LJFF = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(18));
            data.LJI = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(19));
            data.LJII = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(20));
            data.LJIIIIZZ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(21));
            data.LJIIIZ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(22));
            data.LJIIJ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(23));
            data.LJIIJJI = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(17));
            data.LJIIL = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(24));
            data.LJIILIIL = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(25));
            data.LJIILJJIL = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(26));
            data.LJIILL = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(27));
            data.LJIILLIIL = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(2));
            data.LJIIZILJ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(3));
            data.LJIJ = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(4));
            data.LJIJI = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(5));
            data.LJIJJ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(7));
            data.LJIJJLI = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(9));
            data.LJIL = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(10));
            data.LJJ = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(11));
            data.LJJIFFI = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(12));
            data.LJJII = C594002Df.LIZIZ(arrayList, new AObjectS141S0000000_51(13));
            data.LJJI = C594002Df.LIZ(arrayList, new AObjectS141S0000000_51(14));
        }
        if (data.LJJIIZ <= 2) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SimpleKPerfReporter$reportScrollPerformance$$inlined$launchPerformanceReport$1(this, "kmp_compose_scroll_performance", data, null), 3, null);
    }
}
