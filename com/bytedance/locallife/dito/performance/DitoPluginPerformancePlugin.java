package com.bytedance.locallife.dito.performance;

import X.C1906380zbF;
import X.C1912680zlP;
import X.C1915800zqR;
import X.C1915880zqZ;
import X.C1915960zqh;
import X.C1916000zql;
import X.C1916390zrO;
import X.InterfaceC1911230zj4;
import X.InterfaceC1915860zqX;
import Y.AObjectS174S0100000_37;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.performance.DitoPluginPerformancePlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoPluginPerformancePlugin extends AbsPerformancePlugin implements InterfaceC1911230zj4 {
    public final long b;
    public final long c;
    public final Map<String, C1916000zql> d;
    public final boolean e;

    @Override // X.InterfaceC1911230zj4
    public final void LIZIZ(C1915880zqZ<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    public DitoPluginPerformancePlugin() {
        long j;
        boolean zLJ;
        Dito dito = Dito.LIZ;
        InterfaceC1915860zqX interfaceC1915860zqX = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        long j2 = 0;
        if (interfaceC1915860zqX != null) {
            interfaceC1915860zqX.LIZ();
            j = 0;
        } else {
            j = -1;
        }
        this.b = j;
        InterfaceC1915860zqX interfaceC1915860zqX2 = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        if (interfaceC1915860zqX2 != null) {
            interfaceC1915860zqX2.LIZJ();
        } else {
            j2 = -1;
        }
        this.c = j2;
        this.d = new LinkedHashMap();
        InterfaceC1915860zqX interfaceC1915860zqX3 = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        if (interfaceC1915860zqX3 != null) {
            zLJ = interfaceC1915860zqX3.LJ();
        } else {
            zLJ = false;
        }
        this.e = zLJ;
    }

    @Override // com.bytedance.locallife.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        PerformanceGatherStage performanceGatherStageLIZLLL;
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        LIZLLL().a = this;
        LIZLLL().LJJLIIIIJ().observeForever(new Observer<C1906380zbF>() { // from class: X.0zqY
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Dito dito = Dito.LIZ;
                InterfaceC1916280zrD interfaceC1916280zrD = (InterfaceC1916280zrD) Dito.LIZ().LIZ(InterfaceC1916280zrD.class);
                if (interfaceC1916280zrD != null) {
                    DitoPluginPerformancePlugin ditoPluginPerformancePlugin = this.a;
                    ditoPluginPerformancePlugin.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1915800zqR.LIZLLL(linkedHashMap, ditoPluginPerformancePlugin.LJFF());
                    Map<String, C1916000zql> map = ditoPluginPerformancePlugin.d;
                    if (!map.isEmpty()) {
                        for (Map.Entry<String, C1916000zql> entry : map.entrySet()) {
                            if (entry.getValue().LIZJ > ditoPluginPerformancePlugin.b) {
                                String key = entry.getKey();
                                C1916000zql value = entry.getValue();
                                long j = ditoPluginPerformancePlugin.c;
                                value.getClass();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("total_cost", Long.valueOf(value.LIZJ));
                                Map<String, C1915960zqh> map2 = value.LIZLLL;
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
                                    if (((C1915960zqh) entry2.getValue()).LIZIZ() > j) {
                                        linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                                    }
                                }
                                linkedHashMap2.putAll(linkedHashMap3);
                                linkedHashMap.put(key, linkedHashMap2);
                            }
                        }
                    }
                    interfaceC1916280zrD.LIZ("dito_plugin_performance_chain_statics", C1915800zqR.LJI(linkedHashMap));
                }
                this.a.LIZLLL().LJJLIIIIJ().removeObserver(this);
            }
        });
        Dito dito = Dito.LIZ;
        InterfaceC1915860zqX interfaceC1915860zqX = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        if (interfaceC1915860zqX != null) {
            performanceGatherStageLIZLLL = interfaceC1915860zqX.LIZLLL();
        } else {
            performanceGatherStageLIZLLL = null;
        }
        if (performanceGatherStageLIZLLL == PerformanceGatherStage.FMP) {
            LIZLLL().LJJLIIIJJI().observeForever(new AObjectS174S0100000_37(this, 30));
        }
    }

    @Override // X.InterfaceC1911230zj4
    public final void LIZ(C1915880zqZ<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        String strLIZIZ = observer.f;
        if (strLIZIZ == null) {
            androidx.lifecycle.Observer<? super Object> observer2 = observer.a;
            Dito dito = Dito.LIZ;
            strLIZIZ = C1915800zqR.LIZIZ(observer2, C1912680zlP.LJIIJ().getPerformancePluginParseEnclosingClass());
            observer.f = strLIZIZ;
        }
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>observerObjTargetName:");
        sb.append(strLIZIZ);
        c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        Object c1916000zql = linkedHashMap.get(strLIZIZ);
        if (c1916000zql == null) {
            c1916000zql = new C1916000zql(strLIZIZ, this.e);
            linkedHashMap.put(strLIZIZ, c1916000zql);
        }
        C1916000zql c1916000zql2 = (C1916000zql) c1916000zql;
        String str = observer.b;
        long jLIZ = observer.LIZ();
        if (str != null) {
            c1916000zql2.LIZJ += jLIZ;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) c1916000zql2.LIZLLL;
            Object c1915960zqh = linkedHashMap2.get(str);
            if (c1915960zqh == null) {
                c1915960zqh = new C1915960zqh(str, 0L, 0L, null, null);
                linkedHashMap2.put(str, c1915960zqh);
            }
            C1915960zqh c1915960zqh2 = (C1915960zqh) c1915960zqh;
            c1915960zqh2.LIZJ(c1915960zqh2.LIZ() + 1);
            c1915960zqh2.LIZLLL(c1915960zqh2.LIZIZ() + jLIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1916000zql2.LIZ);
            sb2.append(" totalCost:");
            sb2.append(c1916000zql2.LIZJ);
            sb2.append(',');
            sb2.append(c1915960zqh2.LIZ);
            sb2.append(" cost:");
            sb2.append(c1915960zqh2.LIZIZ());
            c1916390zrO.d("DitoPerformance", StringBuilderCache.release(sb2));
            if (c1916000zql2.LIZIZ) {
                c1915960zqh2.LJFF(Long.valueOf(System.currentTimeMillis() - jLIZ));
                c1915960zqh2.LJ(str);
            }
        }
    }
}
