package com.ss.android.ugc.aweme.dito.performance;

import X.C1911940zkD;
import X.C1915790zqQ;
import X.C1916080zqt;
import X.C1916100zqv;
import X.C1916120zqx;
import X.C1916200zr5;
import X.C1916260zrB;
import X.InterfaceC1915970zqi;
import Y.AObjectS174S0100000_37;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoActionPerformancePlugin extends AbsPerformancePlugin {
    public C1916080zqt b;
    public final long c;
    public final boolean d;

    public DitoActionPerformancePlugin() {
        long j;
        Dito dito = Dito.LIZ;
        InterfaceC1915970zqi interfaceC1915970zqi = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi != null) {
            interfaceC1915970zqi.LIZIZ();
            j = 0;
        } else {
            j = -1;
        }
        this.c = j;
        InterfaceC1915970zqi interfaceC1915970zqi2 = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi2 != null) {
            interfaceC1915970zqi2.LJ();
        }
        this.d = false;
    }

    @Override // com.ss.android.ugc.aweme.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        PerformanceGatherStage performanceGatherStageLJFF;
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        this.b = new C1916080zqt(ditoViewMode.i);
        LIZLLL().LJJLI().observeForever(new AObjectS174S0100000_37(this, 46));
        Dito dito = Dito.LIZ;
        InterfaceC1915970zqi interfaceC1915970zqi = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi != null) {
            performanceGatherStageLJFF = interfaceC1915970zqi.LJFF();
        } else {
            performanceGatherStageLJFF = null;
        }
        if (performanceGatherStageLJFF == PerformanceGatherStage.FMP) {
            LIZLLL().LJJLIIIJILLIZJL().observeForever(new AObjectS174S0100000_37(this, 47));
        }
    }

    public final JSONObject LJII(boolean z) {
        C1916120zqx c1916120zqx;
        Long l;
        C1916080zqt c1916080zqt = null;
        if (this.b == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1915790zqQ.LIZLLL(linkedHashMap, LJFF());
        if (z) {
            C1916080zqt c1916080zqt2 = this.b;
            if (c1916080zqt2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ditoActionTimingCollector");
            } else {
                c1916080zqt = c1916080zqt2;
            }
            Map<C1911940zkD, C1916120zqx> map = c1916080zqt.LIZIZ;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                String str = ((C1911940zkD) entry.getKey()).LJFF;
                if (str == null) {
                    str = "";
                }
                linkedHashMap2.put(str, entry.getValue());
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                Object key = entry2.getKey();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("start_ts", ((C1916120zqx) entry2.getValue()).LIZ);
                pairArr[1] = TuplesKt.to("cost", ((C1916120zqx) entry2.getValue()).LIZIZ);
                Map<String, C1916260zrB> map2 = ((C1916120zqx) entry2.getValue()).LIZJ;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Map.Entry entry3 : ((LinkedHashMap) map2).entrySet()) {
                    linkedHashMap4.put(entry3.getKey(), MapsKt__MapsKt.mapOf(TuplesKt.to("start_ts", ((C1916260zrB) entry3.getValue()).LIZIZ), TuplesKt.to("cost", ((C1916260zrB) entry3.getValue()).LIZJ)));
                }
                pairArr[2] = TuplesKt.to("handlers_timing", linkedHashMap4);
                linkedHashMap3.put(key, MapsKt__MapsKt.mapOf(pairArr));
            }
            linkedHashMap.putAll(linkedHashMap3);
        } else {
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            C1916080zqt c1916080zqt3 = this.b;
            if (c1916080zqt3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ditoActionTimingCollector");
            } else {
                c1916080zqt = c1916080zqt3;
            }
            for (Map.Entry entry4 : ((LinkedHashMap) c1916080zqt.LIZIZ).entrySet()) {
                String str2 = ((C1911940zkD) entry4.getKey()).LJFF;
                if (str2 != null && (l = (c1916120zqx = (C1916120zqx) entry4.getValue()).LIZIZ) != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > this.c) {
                        Object c1916100zqv = linkedHashMap5.get(str2);
                        if (c1916100zqv == null) {
                            c1916100zqv = new C1916100zqv(0L, 0L);
                            linkedHashMap5.put(str2, c1916100zqv);
                        }
                        C1916100zqv c1916100zqv2 = (C1916100zqv) c1916100zqv;
                        c1916100zqv2.LJ(c1916100zqv2.LIZJ() + 1);
                        c1916100zqv2.LJFF(c1916100zqv2.LIZLLL() + jLongValue);
                        for (C1916260zrB c1916260zrB : ((LinkedHashMap) c1916120zqx.LIZJ).values()) {
                            Map<String, C1916200zr5> mapLIZ = c1916100zqv2.LIZ();
                            if (mapLIZ != null) {
                                String str3 = c1916260zrB.LIZ;
                                C1916200zr5 c1916200zr5 = mapLIZ.get(str3);
                                if (c1916200zr5 == null) {
                                    c1916200zr5 = new C1916200zr5(0L, 0L);
                                    mapLIZ.put(str3, c1916200zr5);
                                }
                                C1916200zr5 c1916200zr52 = c1916200zr5;
                                c1916200zr52.LJ(c1916200zr52.LIZIZ() + 1);
                                Long l2 = c1916260zrB.LIZJ;
                                if (l2 != null) {
                                    c1916200zr52.LIZLLL(c1916200zr52.LIZ() + l2.longValue());
                                }
                            }
                        }
                    }
                }
            }
            linkedHashMap.putAll(linkedHashMap5);
        }
        return C1915790zqQ.LJI(linkedHashMap);
    }
}
