package com.bytedance.libcore.perfcollector;

import X.C1273590j8c;
import X.C1273600j8d;
import X.C1273620j8f;
import X.C1273910j98;
import X.C1274730jAS;
import X.C1274860jAf;
import X.InterfaceC1273540j8X;
import X.RunnableC1273580j8b;
import android.os.Handler;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelMemoryPerfCollector;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelMemoryPerfCollector extends C1273620j8f implements InterfaceC1273540j8X {
    public static C1273590j8c LIZIZ;
    public static volatile boolean LJ;
    public static final ScalpelMemoryPerfCollector LIZ = new ScalpelMemoryPerfCollector();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(185));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(184));
    public static final RunnableC1273580j8b LJFF = new Runnable() { // from class: X.0j8b
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ScalpelMemoryPerfCollector.LIZ.getClass();
            C1274720jAR c1274720jARLJ = ScalpelMemoryPerfCollector.LJ(false);
            PerfDataManager.LIZIZ(c1274720jARLJ.LIZ, PerfInfoType.TypeMemory, c1274720jARLJ.LIZ());
            if (ScalpelMemoryPerfCollector.LJ) {
                ((Handler) ScalpelMemoryPerfCollector.LIZJ.getValue()).postDelayed(this, 30000L);
            }
        }
    };
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(183));

    @Override // X.InterfaceC1273570j8a
    public final void init() {
        ((C1274860jAf) LJI.getValue()).init();
    }

    @Override // X.InterfaceC1273540j8X
    public final void start() {
        if (LJ) {
            return;
        }
        Lazy lazy = LIZJ;
        C1273590j8c c1273590j8c = new C1273590j8c((Handler) lazy.getValue());
        C1273600j8d c1273600j8d = new C1273600j8d(c1273590j8c);
        C1273590j8c c1273590j8c2 = c1273600j8d.LIZ;
        boolean z = LightLeakCanary.LIZ;
        c1273590j8c2.LIZJ = LightLeakCanary.LIZIZ();
        c1273600j8d.LIZ.LIZLLL = LightLeakCanary.LIZJ();
        new WeakReference(c1273600j8d);
        LIZIZ = c1273590j8c;
        C1273910j98 c1273910j98 = (C1273910j98) LIZLLL.getValue();
        if (c1273910j98 != null) {
            c1273910j98.LIZLLL(this);
        }
        ((Handler) lazy.getValue()).postDelayed(LJFF, 30000L);
        LJ = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1274720jAR LJ(boolean r10) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.libcore.perfcollector.ScalpelMemoryPerfCollector.LJ(boolean):X.0jAR");
    }

    @Override // X.InterfaceC1273540j8X
    public final void LIZLLL(List<Object> perfInfoList, boolean z) {
        Intrinsics.checkNotNullParameter(perfInfoList, "perfInfoList");
        perfInfoList.add(LJ(true));
    }

    @Override // X.InterfaceC1273920j99
    public final void LIZ(long j, long j2, long j3, long j4) {
        C1274730jAS c1274730jAS;
        C1273590j8c c1273590j8c;
        C1273590j8c c1273590j8c2 = LIZIZ;
        if (c1273590j8c2 != null && (c1274730jAS = c1273590j8c2.LJ) != null) {
            long j5 = j3 - j;
            if (j5 > 64 && j5 - (j4 - j2) > 24 && (c1273590j8c = LIZIZ) != null) {
                ((ArrayList) c1273590j8c.LIZIZ).add(c1274730jAS);
            }
        }
        C1273590j8c c1273590j8c3 = LIZIZ;
        if (c1273590j8c3 != null) {
            c1273590j8c3.LJ = null;
        }
    }
}
