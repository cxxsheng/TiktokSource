package com.bytedance.locallife.dito.performance;

import X.C1916020zqn;
import X.C1916390zrO;
import X.InterfaceC1915860zqX;
import Y.AObjectS174S0100000_37;
import Y.AObserverS259S0100000_29;
import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.FmpType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoComponentPerformancePlugin extends AbsComponentLifecyclePlugin {
    public FmpType b;
    public final ConcurrentHashMap<String, C1916020zqn> c = new ConcurrentHashMap<>();
    public final InterfaceC1915860zqX d;

    public DitoComponentPerformancePlugin() {
        Dito dito = Dito.LIZ;
        this.d = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
    }

    @Override // com.bytedance.locallife.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        this.a = ditoViewMode;
        LIZLLL().LJIIJ().observeForever(new AObserverS267S0100000_37(this, 70));
        LIZLLL().LJII().observeForever(new AObserverS267S0100000_37(this, 71));
        LIZLLL().LJIILL().observeForever(new AObserverS267S0100000_37(this, 72));
        LIZLLL().LJIILIIL().observeForever(new AObserverS259S0100000_29(this, 6));
        LIZLLL().LJJLJ(1, "card_fmp_result").observe(LJ(), new AObserverS267S0100000_37(this, 62));
        LIZLLL().LJIJJ().observe(LJ(), new AObserverS267S0100000_37(this, 63));
        LIZLLL().LJIIL().observeForever(new AObserverS267S0100000_37(this, 64));
        LIZLLL().LJJLIIIJJI().observeForever(new AObjectS174S0100000_37(this, 25));
    }

    public final C1916020zqn LJII(String str, String str2, Function1<? super C1916020zqn, Unit> function1) {
        C1916020zqn c1916020zqnPutIfAbsent;
        ConcurrentHashMap<String, C1916020zqn> concurrentHashMap = this.c;
        C1916020zqn c1916020zqn = concurrentHashMap.get(str);
        if (c1916020zqn == null && (c1916020zqnPutIfAbsent = concurrentHashMap.putIfAbsent(str, (c1916020zqn = new C1916020zqn(str2, null, false)))) != null) {
            c1916020zqn = c1916020zqnPutIfAbsent;
        }
        C1916020zqn c1916020zqn2 = c1916020zqn;
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(c1916020zqn2, "this");
            function1.invoke(c1916020zqn2);
        }
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customTag:");
        sb.append(str);
        sb.append(",componentSubType:");
        sb.append(str2);
        sb.append(",timingInfo:");
        sb.append(c1916020zqn2);
        c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        return c1916020zqn2;
    }
}
