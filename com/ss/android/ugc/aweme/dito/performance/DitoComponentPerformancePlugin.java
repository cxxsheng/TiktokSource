package com.ss.android.ugc.aweme.dito.performance;

import X.C03GC;
import X.C1916030zqo;
import X.C1916670zrq;
import X.C508890Jqm;
import X.InterfaceC1915970zqi;
import Y.AObjectS174S0100000_37;
import Y.AObserverS267S0100000_37;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.FmpType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoComponentPerformancePlugin extends AbsComponentLifecyclePlugin {
    public FmpType b;
    public final ConcurrentHashMap<String, C1916030zqo> c = new ConcurrentHashMap<>();
    public final InterfaceC1915970zqi d;

    public DitoComponentPerformancePlugin() {
        Dito dito = Dito.LIZ;
        this.d = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
    }

    @Override // com.ss.android.ugc.aweme.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        this.a = ditoViewMode;
        LIZLLL().LJIIJ().observeForever(new C508890Jqm(new ALambdaS921S0100000_37((AbsComponentLifecyclePlugin) this, 330)));
        LIZLLL().LJII().observeForever(new C508890Jqm(new ALambdaS921S0100000_37((AbsComponentLifecyclePlugin) this, 331)));
        LIZLLL().LJIILL().observeForever(new C508890Jqm(new ALambdaS921S0100000_37((AbsComponentLifecyclePlugin) this, 332)));
        LIZLLL().LJIILIIL().observeForever(new C508890Jqm(new ALambdaS921S0100000_37((AbsComponentLifecyclePlugin) this, 333)));
        LIZLLL().LJJLIL(1, "card_fmp_result").observe(LJ(), new AObserverS267S0100000_37(this, 174));
        LIZLLL().LJIJJ().observe(LJ(), new C03GC(new ALambdaS921S0100000_37(this, 335)));
        LIZLLL().LJIIL().observeForever(new C03GC(new ALambdaS921S0100000_37(this, 336)));
        LIZLLL().LJJLIIIJILLIZJL().observeForever(new AObjectS174S0100000_37(this, 48));
    }

    public final C1916030zqo LJII(String str, String str2, Function1<? super C1916030zqo, Unit> function1) {
        C1916030zqo c1916030zqoPutIfAbsent;
        ConcurrentHashMap<String, C1916030zqo> concurrentHashMap = this.c;
        C1916030zqo c1916030zqo = concurrentHashMap.get(str);
        if (c1916030zqo == null && (c1916030zqoPutIfAbsent = concurrentHashMap.putIfAbsent(str, (c1916030zqo = new C1916030zqo(str2, null, false)))) != null) {
            c1916030zqo = c1916030zqoPutIfAbsent;
        }
        C1916030zqo c1916030zqo2 = c1916030zqo;
        if (function1 != null) {
            Intrinsics.checkNotNull(c1916030zqo2);
            function1.invoke(c1916030zqo2);
        }
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customTag:");
        sb.append(str);
        sb.append(",componentSubType:");
        sb.append(str2);
        sb.append(",timingInfo:");
        sb.append(c1916030zqo2);
        c1916670zrq.i("DitoPerformance", StringBuilderCache.release(sb));
        return c1916030zqo2;
    }
}
