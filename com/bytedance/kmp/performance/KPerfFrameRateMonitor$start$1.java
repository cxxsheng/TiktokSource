package com.bytedance.kmp.performance;

import X.C1GNT;
import X.C1GNZ;
import X.C390470FCo;
import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import com.bytedance.kmp.performance.model.PerformanceMetrics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class KPerfFrameRateMonitor$start$1 extends FunctionReferenceImpl implements Function1<C1GNT, Unit> {
    public KPerfFrameRateMonitor$start$1(Object obj) {
        super(1, obj, C1GNZ.class, "handleFrameEvent", "handleFrameEvent(Lcom/bytedance/kmp/performance/model/FrameTimingData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1GNT c1gnt) {
        invoke2(c1gnt);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1GNT p0) {
        int i;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1GNZ c1gnz = (C1GNZ) this.receiver;
        c1gnz.getClass();
        C390470FCo c390470FCo = p0.LIZ;
        long j = 1000;
        long j2 = c390470FCo.LIZIZ / j;
        long j3 = c390470FCo.LIZJ / j;
        if (c1gnz.g == 0 && c1gnz.d.LJJIIZ == 1) {
            c1gnz.g = j3;
        }
        long j4 = c1gnz.j;
        if (j4 != 0 && j4 >= c1gnz.h && (i = (int) (j3 - j4)) > 0) {
            PerformanceMetrics performanceMetrics = c1gnz.d;
            performanceMetrics.LJJIIZ++;
            KPerfFrameTraceData kPerfFrameTraceData = p0.LIZIZ;
            kPerfFrameTraceData.LIZLLL = 60;
            kPerfFrameTraceData.LIZIZ = (int) (j2 - j4);
            kPerfFrameTraceData.LIZJ = i;
            performanceMetrics.LJJIIJ.add(kPerfFrameTraceData);
            c1gnz.c += i;
            if (i > 16666) {
                c1gnz.d.LJJIIZI++;
                c1gnz.e++;
            } else {
                c1gnz.e = 0;
            }
            int i2 = c1gnz.e;
            if (i2 == 25) {
                c1gnz.d.LJJIJIIJIL++;
            } else if (i2 == 6) {
                c1gnz.d.LJJIJIIJI++;
            } else if (i2 == 3) {
                c1gnz.d.LJJIJ++;
            }
            long j5 = j2 - c1gnz.j;
            long j6 = 16666;
            if (j5 > j6) {
                PerformanceMetrics performanceMetrics2 = c1gnz.d;
                performanceMetrics2.LJJIJLIJ++;
                performanceMetrics2.LJJIJL += (int) (j5 - j6);
            }
        }
        c1gnz.j = p0.LIZ.LIZJ / j;
    }
}
