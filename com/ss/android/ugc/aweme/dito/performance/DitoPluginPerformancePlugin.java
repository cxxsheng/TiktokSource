package com.ss.android.ugc.aweme.dito.performance;

import X.C1906430zbK;
import X.C1915790zqQ;
import X.C1915890zqa;
import X.C1915990zqk;
import X.C1916010zqm;
import X.C1916670zrq;
import X.InterfaceC1910930zia;
import X.InterfaceC1915970zqi;
import Y.AObjectS174S0100000_37;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dito.performance.DitoPluginPerformancePlugin;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoPluginPerformancePlugin extends AbsPerformancePlugin implements InterfaceC1910930zia {
    public final long b;
    public final long c;
    public final Map<String, C1916010zqm> d;
    public final boolean e;

    @Override // X.InterfaceC1910930zia
    public final void LIZ(C1915890zqa<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    public DitoPluginPerformancePlugin() {
        long j;
        Dito dito = Dito.LIZ;
        InterfaceC1915970zqi interfaceC1915970zqi = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        long j2 = 0;
        if (interfaceC1915970zqi != null) {
            interfaceC1915970zqi.LIZ();
            j = 0;
        } else {
            j = -1;
        }
        this.b = j;
        InterfaceC1915970zqi interfaceC1915970zqi2 = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi2 != null) {
            interfaceC1915970zqi2.LIZJ();
        } else {
            j2 = -1;
        }
        this.c = j2;
        this.d = new LinkedHashMap();
        InterfaceC1915970zqi interfaceC1915970zqi3 = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi3 != null) {
            interfaceC1915970zqi3.LJ();
        }
        this.e = false;
    }

    @Override // com.ss.android.ugc.aweme.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        PerformanceGatherStage performanceGatherStageLIZLLL;
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        LIZLLL().a = this;
        LIZLLL().LJJLI().observeForever(new Observer<C1906430zbK>() { // from class: X.0zqj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Dito dito = Dito.LIZ;
                InterfaceC1916270zrC interfaceC1916270zrC = (InterfaceC1916270zrC) Dito.LIZ().LIZ(InterfaceC1916270zrC.class);
                if (interfaceC1916270zrC != null) {
                    DitoPluginPerformancePlugin ditoPluginPerformancePlugin = this.a;
                    ditoPluginPerformancePlugin.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1915790zqQ.LIZLLL(linkedHashMap, ditoPluginPerformancePlugin.LJFF());
                    Map<String, C1916010zqm> map = ditoPluginPerformancePlugin.d;
                    if (!map.isEmpty()) {
                        for (Map.Entry<String, C1916010zqm> entry : map.entrySet()) {
                            if (entry.getValue().LIZJ > ditoPluginPerformancePlugin.b) {
                                String key = entry.getKey();
                                C1916010zqm value = entry.getValue();
                                long j = ditoPluginPerformancePlugin.c;
                                value.getClass();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("total_cost", Long.valueOf(value.LIZJ));
                                Map<String, C1915990zqk> map2 = value.LIZLLL;
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
                                    if (((C1915990zqk) entry2.getValue()).LIZIZ() > j) {
                                        linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                                    }
                                }
                                linkedHashMap2.putAll(linkedHashMap3);
                                linkedHashMap.put(key, linkedHashMap2);
                            }
                        }
                    }
                    interfaceC1916270zrC.LIZ("dito_plugin_performance_chain_statics", C1915790zqQ.LJI(linkedHashMap));
                }
                this.a.LIZLLL().LJJLI().removeObserver(this);
            }
        });
        Dito dito = Dito.LIZ;
        InterfaceC1915970zqi interfaceC1915970zqi = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi != null) {
            performanceGatherStageLIZLLL = interfaceC1915970zqi.LIZLLL();
        } else {
            performanceGatherStageLIZLLL = null;
        }
        if (performanceGatherStageLIZLLL == PerformanceGatherStage.FMP) {
            LIZLLL().LJJLIIIJILLIZJL().observeForever(new AObjectS174S0100000_37(this, 53));
        }
    }

    @Override // X.InterfaceC1910930zia
    public final void LIZIZ(C1915890zqa<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        String strLIZIZ = observer.f;
        if (strLIZIZ == null) {
            androidx.lifecycle.Observer<? super Object> observer2 = observer.a;
            Dito dito = Dito.LIZ;
            strLIZIZ = C1915790zqQ.LIZIZ(observer2, Dito.LIZJ().getPerformancePluginParseEnclosingClass());
            observer.f = strLIZIZ;
        }
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>observerObjTargetName:");
        sb.append(strLIZIZ);
        c1916670zrq.i("DitoPerformance", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        Object c1916010zqm = linkedHashMap.get(strLIZIZ);
        if (c1916010zqm == null) {
            c1916010zqm = new C1916010zqm(strLIZIZ, this.e);
            linkedHashMap.put(strLIZIZ, c1916010zqm);
        }
        C1916010zqm c1916010zqm2 = (C1916010zqm) c1916010zqm;
        String str = observer.b;
        long jLIZ = observer.LIZ();
        if (str != null) {
            c1916010zqm2.LIZJ += jLIZ;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) c1916010zqm2.LIZLLL;
            Object c1915990zqk = linkedHashMap2.get(str);
            if (c1915990zqk == null) {
                c1915990zqk = new C1915990zqk(str, 0L, 0L, null, null);
                linkedHashMap2.put(str, c1915990zqk);
            }
            C1915990zqk c1915990zqk2 = (C1915990zqk) c1915990zqk;
            c1915990zqk2.LIZJ(c1915990zqk2.LIZ() + 1);
            c1915990zqk2.LIZLLL(c1915990zqk2.LIZIZ() + jLIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1916010zqm2.LIZ);
            sb2.append(" totalCost:");
            sb2.append(c1916010zqm2.LIZJ);
            sb2.append(',');
            sb2.append(c1915990zqk2.LIZ);
            sb2.append(" cost:");
            sb2.append(c1915990zqk2.LIZIZ());
            c1916670zrq.d("DitoPerformance", StringBuilderCache.release(sb2));
            if (c1916010zqm2.LIZIZ) {
                c1915990zqk2.LJFF(Long.valueOf(System.currentTimeMillis() - jLIZ));
                c1915990zqk2.LJ(str);
            }
        }
    }
}
